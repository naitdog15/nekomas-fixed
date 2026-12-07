package net.greenjab.nekomasfixed.render.block.entity.state;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;

public class ClamBlockEntityRenderState extends BlockEntityRenderState {
	public float lidAnimationProgress;
	public float yaw;
	public ClamBlockEntityRenderState.Variant variant = ClamBlockEntityRenderState.Variant.REGULAR;
	public ItemStackRenderState itemRenderState = new ItemStackRenderState();

	public enum Variant {
		BLUE,
		PINK,
		PURPLE,
		REGULAR
	}
}
