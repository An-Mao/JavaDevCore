package dev.anye.core.color;

public interface IStateColor {
	IFadeColor normal();

	default int normalSolidColor(){
		return normal().leftTopColor();
	}
	default IFadeColor hover(){return normal();}

	default int hoverSolidColor() {
		return hover().leftTopColor();
	}
	default IFadeColor selected(){return normal();}

	default int selectedSolidColor() {
		return selected().leftTopColor();
	}
}
