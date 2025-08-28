package fr.sandro642.github;

public class Main {

    public static void main(String[] args) {
        String[] transactions = {"Sandro -> Bob : 2", "Bob -> Alice : 10", "Alice -> Sandro : 5"};
        BlockFactory genesisBlock = new BlockFactory(0, transactions);

        String[] transactions2 = {"Sandro -> Bob : 35", "Bob -> Alice : 5", "Alice -> Sandro : 2"};
        BlockFactory secondBlock = new BlockFactory(genesisBlock.getBlockHash(), transactions2);

        String[] transactions3 = {"Sandro -> Bob : 7", "Bob -> Alice : 3", "Alice -> Sandro : 1"};
        BlockFactory thirdBlock = new BlockFactory(secondBlock.getBlockHash(), transactions3);

        System.out.println(genesisBlock.getBlockHash());
        System.out.println(secondBlock.getBlockHash());
        System.out.println(thirdBlock.getBlockHash());
    }
}
