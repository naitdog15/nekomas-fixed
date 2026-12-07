package net.greenjab.nekomasfixed.render.entity.state;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.core.Direction;

public class SpearEntityRenderState extends EntityRenderState {
	public ItemStackRenderState spearRenderState = new ItemStackRenderState();
	public Direction direction = Direction.UP;
	public int duration;
	public int light = 15728880;
}
