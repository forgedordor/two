package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqbt implements dqbu {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/voice/audioplayer/DefaultSoundEffectPlayer");
    public static final AudioAttributes b = new AudioAttributes.Builder().setUsage(13).setContentType(4).build();
    public final Context c;
    private final fdjx d;
    private final fdjq e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqbt(Context context, fdjx fdjxVar, fdjq fdjqVar) {
        context.getClass();
        fdjxVar.getClass();
        fdjqVar.getClass();
        this.c = context;
        this.d = fdjxVar;
        this.e = fdjqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (defpackage.fdin.a(r2, r5, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dqbu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fcxy fcxyVar) throws Throwable {
        dqbo dqboVar;
        if (fcxyVar instanceof dqbo) {
            dqboVar = (dqbo) fcxyVar;
            int i2 = dqboVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dqboVar.d = i2 - Integer.MIN_VALUE;
            } else {
                dqboVar = new dqbo(this, fcxyVar);
            }
        }
        Object objA = dqboVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = dqboVar.d;
        if (i3 == 0) {
            fctl.b(objA);
            fdjq fdjqVar = this.e;
            dqbs dqbsVar = new dqbs(null);
            dqboVar.a = i;
            dqboVar.d = 1;
            objA = fdin.a(fdjqVar, dqbsVar, dqboVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        i = dqboVar.a;
        fctl.b(objA);
        fcyh fcyhVarHE = this.d.hE();
        dqbr dqbrVar = new dqbr((MediaPlayer) objA, this, i, null);
        dqboVar.d = 2;
    }
}
