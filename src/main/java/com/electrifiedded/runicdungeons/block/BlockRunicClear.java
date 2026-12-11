package com.electrifiedded.runicdungeons.block;

import net.minecraft.block.material.Material;

/** Non-opaque cube (1.7 isOpaqueCube() == false: lamps). */
public class BlockRunicClear extends BlockRunic {
    public BlockRunicClear(Material material) {
        super(material);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }
}
