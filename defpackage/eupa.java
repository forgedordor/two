package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eupa {
    public final String a;
    public final euoz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eupa(String str, euoz euozVar) {
        this.a = str;
        this.b = euozVar;
        if (!euozVar.b()) {
            throw new IllegalArgumentException("Invalid positive geofilter");
        }
    }
}
