package assignment2;

import tester.Tester;

interface IMotif {
    double totalDifficulty();
    int countMotifs();
    String print();
}

interface ILoMotifs {
    double totalDifficulty();
    int countMotifs();
    String print();
    String printHelp();
}

class EmbroideryPiece {
    String name;
    IMotif motif;

    EmbroideryPiece(String name, IMotif motif) {
        this.name = name;
        this.motif = motif;
    }

    double averageDifficulty() {
        return this.motif.totalDifficulty()
                / this.motif.countMotifs();
    }

    String embroideryInfo() {
        return this.name + ": " + this.motif.print() + ".";
    }
}

class CrossStitchMotif implements IMotif {
    String description;
    double difficulty;

    CrossStitchMotif(String description, double difficulty) {
        this.description = description;
        this.difficulty = difficulty;
    }

    public double totalDifficulty() {
        return this.difficulty;
    }

    public int countMotifs() {
        return 1;
    }

    public String print() {
        return this.description + " (cross stitch)";
    }
}

class ChainStitchMotif implements IMotif {
    String description;
    double difficulty;

    ChainStitchMotif(String description, double difficulty) {
        this.description = description;
        this.difficulty = difficulty;
    }

    public double totalDifficulty() {
        return this.difficulty;
    }

    public int countMotifs() {
        return 1;
    }

    public String print() {
        return this.description + " (chain stitch)";
    }
}

class GroupMotif implements IMotif {
    String description;
    ILoMotifs motifs;

    GroupMotif(String description, ILoMotifs motifs) {
        this.description = description;
        this.motifs = motifs;
    }

    public double totalDifficulty() {
        return this.motifs.totalDifficulty();
    }

    public int countMotifs() {
        return this.motifs.countMotifs();
    }

    public String print() {
        return this.motifs.print();
    }
}

class MtLoMotifs implements ILoMotifs {

    public double totalDifficulty() {
        return 0.0;
    }

    public int countMotifs() {
        return 0;
    }

    public String print() {
        return "";
    }

    public String printHelp() {
        return "";
    }
}

class ConsLoMotifs implements ILoMotifs {
    IMotif first;
    ILoMotifs rest;

    ConsLoMotifs(IMotif first, ILoMotifs rest) {
        this.first = first;
        this.rest = rest;
    }

    public double totalDifficulty() {
        return this.first.totalDifficulty()
                + this.rest.totalDifficulty();
    }

    public int countMotifs() {
        return this.first.countMotifs()
                + this.rest.countMotifs();
    }

    public String print() {
        return this.first.print() + this.rest.printHelp();
    }

    public String printHelp() {
        return ", " + this.first.print()  + this.rest.printHelp();
    }
}

class ExamplesEmbroidery {

    IMotif bird = new CrossStitchMotif("bird", 4.5);
    IMotif tree = new ChainStitchMotif("tree", 3.0);
    IMotif rose = new CrossStitchMotif("rose", 5.0);
    IMotif poppy = new ChainStitchMotif("poppy", 4.75);
    IMotif daisy = new CrossStitchMotif("daisy", 3.2);

    ILoMotifs flowersList =
            new ConsLoMotifs(this.rose,
                    new ConsLoMotifs(this.poppy,
                            new ConsLoMotifs(this.daisy,
                                    new MtLoMotifs())));

    IMotif flowers = new GroupMotif("flowers", this.flowersList);

    ILoMotifs natureList =
            new ConsLoMotifs(this.bird,
                    new ConsLoMotifs(this.tree,
                            new ConsLoMotifs(this.flowers,
                                    new MtLoMotifs())));

    IMotif nature = new GroupMotif("nature", this.natureList);

    EmbroideryPiece pillowCover =
            new EmbroideryPiece("Pillow Cover", this.nature);

    boolean testAverageDifficulty(Tester t) {
        return t.checkInexact(
                this.pillowCover.averageDifficulty(),
                4.09,
                0.01);
    }

    // testEmbroideryInfo in the Embroidery class
    boolean testEmbroideryInfo(Tester t) {
        return t.checkExpect(this.pillowCover.embroideryInfo(),
                "Pillow Cover: bird (cross stitch), tree (chain stitch), rose (cross stitch), poppy (chain stitch), daisy (cross stitch).");
    }
}