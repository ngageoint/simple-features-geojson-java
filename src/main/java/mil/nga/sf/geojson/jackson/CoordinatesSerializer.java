package mil.nga.sf.geojson.jackson;

import mil.nga.sf.geojson.Position;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

/**
 * Coordinates Serializer
 * 
 * @author yutzlejp
 */
public class CoordinatesSerializer extends ValueSerializer<Position> {

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void serialize(Position value, JsonGenerator jgen, SerializationContext context) {
		jgen.writeStartArray();
		jgen.writeNumber(value.getX());
		jgen.writeNumber(value.getY());
		Double alt = value.getZ();
		if (alt != null) {
			jgen.writeNumber(alt);

			for (double d : value.getAdditionalElements()) {
				jgen.writeNumber(d);
			}
		}
		jgen.writeEndArray();
	}

}
