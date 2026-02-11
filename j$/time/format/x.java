package j$.time.format;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.Chronology;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.zone.ZoneRules;
import j$.util.Objects;

/* loaded from: classes9.dex */
public final class x {
    public final TemporalAccessor a;
    public final DateTimeFormatter b;
    public int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        ZoneRules rules;
        Chronology chronology = dateTimeFormatter.e;
        ZoneId zoneId = dateTimeFormatter.f;
        if (chronology != null || zoneId != null) {
            Chronology chronology2 = (Chronology) temporalAccessor.I(j$.time.temporal.k.b);
            ZoneId zoneId2 = (ZoneId) temporalAccessor.I(j$.time.temporal.k.a);
            ChronoLocalDate chronoLocalDateZ = null;
            chronology = Objects.equals(chronology, chronology2) ? null : chronology;
            zoneId = Objects.equals(zoneId, zoneId2) ? null : zoneId;
            if (chronology != null || zoneId != null) {
                Chronology chronology3 = chronology != null ? chronology : chronology2;
                if (zoneId == null) {
                    zoneId2 = zoneId != null ? zoneId : zoneId2;
                    if (chronology != null) {
                        if (temporalAccessor.c(ChronoField.EPOCH_DAY)) {
                            chronoLocalDateZ = chronology3.z(temporalAccessor);
                        } else if (chronology != j$.time.chrono.q.d || chronology2 != null) {
                            for (ChronoField chronoField : ChronoField.values()) {
                                if (chronoField.isDateBased() && temporalAccessor.c(chronoField)) {
                                    throw new DateTimeException(j$.time.c.d("Unable to apply override chronology '", String.valueOf(chronology), "' because the temporal object being formatted contains date fields but does not represent a whole date: ", String.valueOf(temporalAccessor)));
                                }
                            }
                        }
                    }
                    temporalAccessor = new w(chronoLocalDateZ, temporalAccessor, chronology3, zoneId2);
                } else if (temporalAccessor.c(ChronoField.INSTANT_SECONDS)) {
                    temporalAccessor = ((Chronology) Objects.requireNonNullElse(chronology3, j$.time.chrono.q.d)).H(Instant.K(temporalAccessor), zoneId);
                } else {
                    try {
                        rules = zoneId.getRules();
                    } catch (j$.time.zone.e unused) {
                    }
                    ZoneId zoneIdD = rules.g() ? rules.d(Instant.EPOCH) : zoneId;
                    if (zoneIdD instanceof ZoneOffset) {
                        ChronoField chronoField2 = ChronoField.OFFSET_SECONDS;
                        if (temporalAccessor.c(chronoField2) && temporalAccessor.get(chronoField2) != zoneId.getRules().d(Instant.EPOCH).getTotalSeconds()) {
                            throw new DateTimeException(j$.time.c.d("Unable to apply override zone '", String.valueOf(zoneId), "' because the temporal object being formatted has a different offset but does not represent an instant: ", String.valueOf(temporalAccessor)));
                        }
                    }
                    if (zoneId != null) {
                    }
                    if (chronology != null) {
                    }
                    temporalAccessor = new w(chronoLocalDateZ, temporalAccessor, chronology3, zoneId2);
                }
            }
        }
        this.a = temporalAccessor;
        this.b = dateTimeFormatter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Long a(TemporalField temporalField) {
        int i = this.c;
        TemporalAccessor temporalAccessor = this.a;
        if (i <= 0 || temporalAccessor.c(temporalField)) {
            return Long.valueOf(temporalAccessor.A(temporalField));
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(j$.desugar.sun.nio.fs.n nVar) {
        TemporalAccessor temporalAccessor = this.a;
        Object objI = temporalAccessor.I(nVar);
        if (objI == null && this.c == 0) {
            throw new DateTimeException(j$.time.c.d("Unable to extract ", String.valueOf(nVar), " from temporal ", String.valueOf(temporalAccessor)));
        }
        return objI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a.toString();
    }
}
