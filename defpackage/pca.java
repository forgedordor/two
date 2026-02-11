package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: PG */
/* loaded from: classes.dex */
class pca extends GestureDetector.SimpleOnGestureListener {
    protected final pcw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pca(pcw pcwVar) {
        lcg.a(true);
        lcg.a(true);
        lcg.a(true);
        this.a = pcwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static boolean a(pbw pbwVar) {
        return (pbwVar == null || ((acwz) pbwVar).a == null) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void b(pbw pbwVar) {
        boolean z;
        String str;
        pcm pcmVar;
        lcg.a(pbwVar != null);
        if (pbwVar != null) {
            if (((acwz) pbwVar).b != -1) {
                z = true;
            }
            lcg.a(z);
            lcg.a(a(pbwVar));
            pcw pcwVar = this.a;
            acwz acwzVar = (acwz) pbwVar;
            str = acwzVar.a;
            lcg.a(str == null);
            pbj pbjVar = (pbj) pcwVar;
            pcmVar = pbjVar.a;
            if (!pcmVar.c(str)) {
                pcmVar.a.add(str);
                pbjVar.d(str, true);
                pbjVar.e();
                int i = acwzVar.b;
                lcg.a(i != -1);
                lcg.a(pcmVar.c(((acqk) pbjVar.b).b(i)));
                pbjVar.e = new pch(i, pbjVar.c);
            }
            pcmVar.a();
        }
        pbwVar = null;
        z = false;
        lcg.a(z);
        lcg.a(a(pbwVar));
        pcw pcwVar2 = this.a;
        acwz acwzVar2 = (acwz) pbwVar;
        str = acwzVar2.a;
        lcg.a(str == null);
        pbj pbjVar2 = (pbj) pcwVar2;
        pcmVar = pbjVar2.a;
        if (!pcmVar.c(str)) {
        }
        pcmVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c(MotionEvent motionEvent) {
        if (pbz.a(motionEvent.getMetaState(), 1)) {
            this.a.j();
        }
    }
}
