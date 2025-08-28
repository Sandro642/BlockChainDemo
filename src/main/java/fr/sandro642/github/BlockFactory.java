package fr.sandro642.github;

import java.util.Arrays;

public class BlockFactory {

    private int PreviousHash;
    private int BlockHash;
    private String[] Data;

    public BlockFactory(int PreviousHash, String[] Data) {
        this.PreviousHash = PreviousHash;
        this.Data = Data;

        Object[] contens = {Arrays.hashCode(Data), PreviousHash};
        this.BlockHash = Arrays.hashCode(contens);
    }

    public int getPreviousHash() {
        return PreviousHash;
    }

    public int getBlockHash() {
        return BlockHash;
    }
}
