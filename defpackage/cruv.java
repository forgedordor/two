package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cruv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void a(crvi crviVar, crut crutVar) {
        crutVar.copyOnWrite();
        cruu cruuVar = (cruu) crutVar.instance;
        cruu cruuVar2 = cruu.a;
        evtg evtgVar = cruuVar.c;
        if (!evtgVar.c()) {
            cruuVar.c = evsn.mutableCopy(evtgVar);
        }
        cruuVar.c.add(crviVar);
    }
}
