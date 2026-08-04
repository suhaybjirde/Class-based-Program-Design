package assignment1.practiceProblems;

// Problem 10.6 on page 102

import tester.Tester;

// represent information about an image
class Image {
    int width; // in pixels
    int height; // in pixels
    String source;

    Image(int width, int height, String source) {
        this.width = width;
        this.height = height;
        this.source = source;
    }

    // compute area of an image
    int area(){
        return this.width * this.height;
    }

    // determine size of an image as either "small", "medium" and "large"
    String sizeString() {
        if (this.area() <= 10000) {
            return "small";
        } else if (this.area() <= 1000000) {
            return "medium";
        } else {
            return "large";
        }
    }
}

class ExamplesImage {
    ExamplesImage() {};

    Image img1 = new Image(100, 100, "public/images/profile.jpg");
    Image img2 = new Image(100, 1000, "public/images/illustration.jpg");
    Image img3 = new Image(2000, 1000, "public/images/design.jpg");

    boolean testAreaMethod(Tester t) {
        return t.checkExpect(img1.area(), 10000) &&
                t.checkExpect(img2.area(), 100000) &&
                t.checkExpect(img3.area(), 2000000);
    }

    boolean testSizeStringMethod(Tester t) {
        return t.checkExpect(img1.sizeString(), "small") &&
                t.checkExpect(img2.sizeString(), "medium") &&
                t.checkExpect(img3.sizeString(), "large");
    }
}