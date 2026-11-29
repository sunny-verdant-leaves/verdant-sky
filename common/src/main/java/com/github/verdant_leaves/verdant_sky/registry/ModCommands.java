package com.github.verdant_leaves.verdant_sky.registry;

import dev.architectury.event.events.common.CommandRegistrationEvent;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;

import java.util.Collection;
import java.util.Collections;

public class ModCommands {
    public static void register() {
        CommandRegistrationEvent.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("getlexicon")
                // 权限等级 2
                .requires(source -> source.hasPermission(2))
                // 默认无参数时，发给执行者
                .executes(context -> {
                    ServerPlayer player = context.getSource().getPlayerOrException();
                    return executeGive(context.getSource(), Collections.singletonList(player));
                })
                // 实体选择器
                .then(Commands.argument("targets", EntityArgument.players())
                    .executes(context -> {
                        Collection<ServerPlayer> targets = EntityArgument.getPlayers(context, "targets");
                        return executeGive(context.getSource(), targets);
                    })
                )
            );
        });
    }

    private static int executeGive(CommandSourceStack source, Collection<ServerPlayer> targets) {
        Item lexicon = BuiltInRegistries.ITEM.get(new ResourceLocation("botania", "lexicon"));
        
        // 回退
        if (lexicon == Items.AIR) {
            source.sendFailure(Component.translatable("commands.getlexicon.no_lexicon"));
            return 0;
        }

        int successCount = 0;
        int alreadyHasCount = 0;

        for (ServerPlayer player : targets) {
            if (giveLexiconToPlayer(player)) {
                successCount++;
            } else {
                alreadyHasCount++;
                if (targets.size() == 1) {
                    source.sendFailure(Component.translatable("commands.getlexicon.already_has", player.getDisplayName()));
                }
            }
        }

        // 成功发放
        if (successCount > 0) {
            ItemStack successStack = new ItemStack(lexicon);
            if (successCount == 1) {
                // 单人成功
                ServerPlayer target = targets.stream().filter(p -> !p.getInventory().hasAnyMatching(s -> s.is(lexicon))).findFirst().orElse(targets.iterator().next());
                source.sendSuccess(() -> Component.translatable("commands.give.success.single", 1, successStack.getDisplayName(), target.getDisplayName()), true);
            } else {
                // 多人成功
                final int finalSuccessCount = successCount;
                source.sendSuccess(() -> Component.translatable("commands.give.success.multiple", 1, successStack.getDisplayName(), finalSuccessCount), true);
            }
        }

        // 部分已拥有
        if (targets.size() > 1 && alreadyHasCount > 0) {
             final int finalAlready = alreadyHasCount;
             source.sendSuccess(() -> Component.translatable("commands.getlexicon.already_has_multiple", finalAlready), false);
        }

        return successCount;
    }

    /** 如果成功发放返回 true，已拥有或失败返回 false*/
    private static boolean giveLexiconToPlayer(ServerPlayer player) {
        Item lexicon = BuiltInRegistries.ITEM.get(new ResourceLocation("botania", "lexicon"));
        
        if (player.getInventory().hasAnyMatching(stack -> stack.is(lexicon))
        || player.getOffhandItem().is(lexicon)) {
            return false;
        }

        ItemStack stack = new ItemStack(lexicon);
        boolean added = player.getInventory().add(stack);
        
        if (added && stack.isEmpty()) {
            stack.setCount(1);
            
            ItemEntity itemEntity = player.drop(stack, false);
            if (itemEntity != null) {
                itemEntity.makeFakeItem();
            }
            
            // 在世界中播放拾取音效
            player.level().playSound(
                null, player.getX(), player.getY(), player.getZ(), 
                SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 
                0.2F, ((player.getRandom().nextFloat() - player.getRandom().nextFloat()) * 0.7F + 1.0F) * 2.0F
            );
            
            // 刷新客户端 UI
            player.containerMenu.broadcastChanges();
        } else {
            ItemEntity itemEntity = player.drop(stack, false);
            if (itemEntity != null) {
                itemEntity.setNoPickUpDelay();
                itemEntity.setTarget(player.getUUID());
            }
        }
        
        return true;
    }
}