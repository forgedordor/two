package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class deio {
    public static final deio a = new deio(new Object() { // from class: deii
    });
    public final Object b = new Object();
    public defn c;
    public int d;
    public final deii e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deio(deii deiiVar) {
        this.e = deiiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String str;
        synchronized (this.b) {
            str = "ShareableTimeSignalSupplierManager{shareableSimpleClientInitializerFactory=" + toString() + ", createShareableTimeSignalSupplierAdapterTask=" + String.valueOf(this.c) + ", usageCount=" + this.d + "}";
        }
        return str;
    }
}
