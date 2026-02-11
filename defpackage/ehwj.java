package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehwj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ehwk a(ehwb ehwbVar, fcsu fcsuVar) {
        ejwl.m(true, "Every SyncletBinding must have a non-null SyncConfig.");
        ejwl.m(fcsuVar != null, "Every SyncletBinding must have a non-null Synclet.");
        return new ehvz(true, ehwbVar, fcsuVar);
    }
}
