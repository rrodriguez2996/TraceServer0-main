package es.upm.dit.apsv.traceserver.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter @Setter @NoArgsConstructor @ToString
public class Trace {

    @Id
    private String traceId;

    private String truck;
    private long lastSeen;
    private double lat;
    private double lng;

    public Trace(String traceId, String truck, long lastSeen,
                 double lat, double lng) {
        this.traceId = traceId;
        this.truck = truck;
        this.lastSeen = lastSeen;
        this.lat = lat;
        this.lng = lng;
    }

    @Override
    public int hashCode() {
        return traceId != null ? traceId.hashCode() : 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Trace other = (Trace) obj;
        return traceId != null && traceId.equals(other.traceId);
    }
}
