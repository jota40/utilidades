package es.jota.gwt.utils.client.widget.presenter.interfaz;

import com.google.gwt.event.shared.HandlerRegistration;
import com.google.gwt.event.shared.HasHandlers;

import es.jota.gwt.utils.client.widget.presenter.events.ValueAddHandler;

public interface HasValueAddHandlers<T> extends HasHandlers {
	HandlerRegistration addValueAddHandler( ValueAddHandler<T> handler );
}