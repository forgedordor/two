package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnpc {
    public final cczi a;
    public final cczi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnpc(String str, boolean z) {
        dzzf dzzfVar = cdag.b;
        this.a = cdag.h(dzzfVar, str.concat("_heuristric_enabled"), true);
        this.b = cdag.h(dzzfVar, str.concat("_heuristic_ignored"), z);
    }
}
