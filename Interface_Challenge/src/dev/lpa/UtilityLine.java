package dev.lpa;

enum UtilityType { ELECTRICAL, FIBER_OPTIC, GAS, WATER}

public class UtilityLine implements Mappable {
    private String name;
    private UtilityType type;

    public UtilityLine(String name, UtilityType type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public String getLabel() {
        return name +" (" + type + ")";
    }

    @Override
    public String getMarker() {
        return switch (type){
            case ELECTRICAL -> Color.RED+ " " + LineMarker.DASHED;
            case FIBER_OPTIC -> Color.GREEN+ " "+ LineMarker.DOTTED;
            case GAS -> Color.ORAANGE+ " "+ LineMarker.SOLID;
            case WATER -> Color.BLUE+ " "+ LineMarker.SOLID;
            default -> Color.BLACK+ " "+ LineMarker.SOLID;
        };
    }

    @Override
    public Geometry getShape() {
        return Geometry.LINE;
    }

    @Override
    public String toJS0N() {
        return Mappable.super.toJS0N() + """
                , "name": "%s", "utility": "%s" """.formatted(name, type);
    }
}
