package defpackage;

import j$.time.DayOfWeek;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejor {
    public static final ezgy a;
    public static final ezgy b;
    public static final Instant c;
    public final LocalDateTime d;
    public final LocalDateTime e;
    public final LocalDateTime f;
    public final Instant g;
    public final Instant h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    private final String l;
    private final String m;
    private final float n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ezgx ezgxVar = (ezgx) ezgy.a.createBuilder();
        eyba eybaVar = (eyba) eybc.a.createBuilder();
        eybaVar.copyOnWrite();
        ((eybc) eybaVar.instance).d = 1;
        eybaVar.copyOnWrite();
        ((eybc) eybaVar.instance).e = 1;
        eybaVar.copyOnWrite();
        ((eybc) eybaVar.instance).f = 1;
        eybaVar.copyOnWrite();
        ((eybc) eybaVar.instance).g = 0;
        eybaVar.copyOnWrite();
        ((eybc) eybaVar.instance).h = 0;
        eybc eybcVar = (eybc) eybaVar.build();
        ezgxVar.copyOnWrite();
        ezgy ezgyVar = (ezgy) ezgxVar.instance;
        eybcVar.getClass();
        ezgyVar.c = eybcVar;
        ezgyVar.b |= 1;
        eybe eybeVar = eybe.DAY_OF_WEEK_UNSPECIFIED;
        ezgxVar.copyOnWrite();
        ((ezgy) ezgxVar.instance).d = eybeVar.a();
        a = (ezgy) ezgxVar.build();
        ezgx ezgxVar2 = (ezgx) ezgy.a.createBuilder();
        eyba eybaVar2 = (eyba) eybc.a.createBuilder();
        eybaVar2.copyOnWrite();
        ((eybc) eybaVar2.instance).d = 9999;
        eybaVar2.copyOnWrite();
        ((eybc) eybaVar2.instance).e = 12;
        eybaVar2.copyOnWrite();
        ((eybc) eybaVar2.instance).f = 31;
        eybaVar2.copyOnWrite();
        ((eybc) eybaVar2.instance).g = 23;
        eybaVar2.copyOnWrite();
        ((eybc) eybaVar2.instance).h = 59;
        eybc eybcVar2 = (eybc) eybaVar2.build();
        ezgxVar2.copyOnWrite();
        ezgy ezgyVar2 = (ezgy) ezgxVar2.instance;
        eybcVar2.getClass();
        ezgyVar2.c = eybcVar2;
        ezgyVar2.b |= 1;
        eybe eybeVar2 = eybe.DAY_OF_WEEK_UNSPECIFIED;
        ezgxVar2.copyOnWrite();
        ((ezgy) ezgxVar2.instance).d = eybeVar2.a();
        b = (ezgy) ezgxVar2.build();
        c = Instant.ofEpochMilli(-1L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ejor(ejoq ejoqVar, LocalDateTime localDateTime) {
        int i;
        eybc eybcVar = ejoqVar.a.c;
        LocalDateTime localDateTimeA = eybu.a(eybcVar == null ? eybc.a : eybcVar);
        this.d = localDateTimeA;
        eybc eybcVar2 = ejoqVar.b.c;
        LocalDateTime localDateTimeA2 = eybu.a(eybcVar2 == null ? eybc.a : eybcVar2);
        this.e = localDateTimeA2;
        this.f = localDateTime;
        this.l = ejoqVar.c;
        this.m = ejoqVar.d;
        this.j = ejoqVar.e;
        this.k = ejoqVar.f;
        this.n = ejoqVar.g;
        this.h = (localDateTimeA2.getYear() == 9999 && localDateTimeA2.getMonthValue() == 12 && localDateTimeA2.getDayOfMonth() == 31 && localDateTimeA2.getHour() == 23 && localDateTimeA2.getMinute() == 59) ? c : localDateTime.withHour(localDateTimeA2.getHour()).withMinute(localDateTimeA2.getMinute()).y(ZoneId.systemDefault()).toInstant();
        boolean z = true;
        this.g = (localDateTimeA.getYear() == 1 && localDateTimeA.getMonthValue() == 1 && localDateTimeA.getDayOfMonth() == 1 && localDateTimeA.getHour() == 0 && localDateTimeA.getMinute() == 0) ? c : localDateTime.withHour(localDateTimeA.getHour()).withMinute(localDateTimeA.getMinute()).y(ZoneId.systemDefault()).toInstant();
        ezgy ezgyVar = ejoqVar.a;
        ezgy ezgyVar2 = ejoqVar.b;
        int i2 = ezgyVar.d;
        if (i2 != 0) {
            if (i2 != 0 || (i = ezgyVar2.d) == 0) {
                z = false;
            } else {
                int value = localDateTime.getDayOfWeek().getValue();
                if (i2 != i ? i2 >= i ? (i2 > value || value > DayOfWeek.SUNDAY.getValue()) && (value > i || value < DayOfWeek.MONDAY.getValue()) : i2 > value || value > i : value != i2) {
                }
            }
        } else if (ezgyVar2.d != 0) {
            i2 = 0;
            if (i2 != 0) {
                z = false;
            }
        }
        this.i = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezgi a() {
        return b(this.h, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezgi b(Instant instant, ezar ezarVar) {
        ezan ezanVar;
        ezgh ezghVar = (ezgh) ezgi.a.createBuilder();
        if (this.j) {
            ezcq ezcqVar = (ezcq) ezcr.a.createBuilder();
            String str = this.l;
            ezcqVar.copyOnWrite();
            ezcr ezcrVar = (ezcr) ezcqVar.instance;
            str.getClass();
            ezcrVar.b = str;
            ezcr ezcrVar2 = (ezcr) ezcqVar.build();
            ezghVar.copyOnWrite();
            ezgi ezgiVar = (ezgi) ezghVar.instance;
            ezcrVar2.getClass();
            ezgiVar.d = ezcrVar2;
            ezgiVar.c = 13;
            ezanVar = ezan.EMOTION;
        } else {
            if (!this.k) {
                return (ezgi) ezghVar.build();
            }
            ezgj ezgjVar = (ezgj) ezgk.a.createBuilder();
            String str2 = this.m;
            ezgjVar.copyOnWrite();
            ezgk ezgkVar = (ezgk) ezgjVar.instance;
            str2.getClass();
            ezgkVar.c = str2;
            ezghVar.copyOnWrite();
            ezgi ezgiVar2 = (ezgi) ezghVar.instance;
            ezgk ezgkVar2 = (ezgk) ezgjVar.build();
            ezgkVar2.getClass();
            ezgiVar2.d = ezgkVar2;
            ezgiVar2.c = 2;
            ezanVar = ezan.FULL_MESSAGE;
        }
        ezgf ezgfVar = (ezgf) ezgg.b.createBuilder();
        long epochMilli = instant.toEpochMilli();
        ezgfVar.copyOnWrite();
        ((ezgg) ezgfVar.instance).p = epochMilli;
        ezai ezaiVar = ezai.RECEIVED;
        ezgfVar.copyOnWrite();
        ((ezgg) ezgfVar.instance).d = ezaiVar.a();
        float f = this.n;
        ezgfVar.copyOnWrite();
        ((ezgg) ezgfVar.instance).f = f;
        ezgfVar.copyOnWrite();
        ((ezgg) ezgfVar.instance).l = ezanVar.a();
        ezal ezalVar = ezal.CONVERSATION_STARTER;
        ezgfVar.copyOnWrite();
        ((ezgg) ezgfVar.instance).g = ezalVar.a();
        if (ezarVar != null) {
            ezgfVar.a(ezarVar);
        }
        ezghVar.copyOnWrite();
        ezgi ezgiVar3 = (ezgi) ezghVar.instance;
        ezgg ezggVar = (ezgg) ezgfVar.build();
        ezggVar.getClass();
        ezgiVar3.e = ezggVar;
        ezgiVar3.b |= 1;
        return (ezgi) ezghVar.build();
    }
}
