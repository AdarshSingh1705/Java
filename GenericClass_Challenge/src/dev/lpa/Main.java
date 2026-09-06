package dev.lpa;

public class Main {

    public static void main(String[] args) {

        var nationalPark = new Park[]{
                new Park("YellowStone", "44.4882, -110.5916"),
                new Park("YellowStone", "36.1085, -112.0965"),
                new Park("YellowStone", "37.8855, -119.5360")
        };

        Layer<Park> parkLayer = new Layer<>(nationalPark);
        parkLayer.renderLayer();

        var majorRivers = new River[]{
                new River("Ganga",
                        "56.1234, -18.6524", "23.3456, -14.65245"),
                new River("Brahmaputra",
                        "45.2347, -76.21345", "34.6345, -98.6789")
        };

        Layer<River> riverLayer = new Layer<>(majorRivers);

        riverLayer.addElements(
                new River("Colorado",
                        "40.7654, -685.7886", "32.7564, -990.8674"),
                new River("Rapti",
                        "25.8754, -87.24536", "24.7635, -89.45687"));
        riverLayer.renderLayer();

    }
}
