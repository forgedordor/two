package defpackage;

import android.content.Context;
import android.media.AudioManager;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xky extends fcyz implements fdat {
    int a;
    final /* synthetic */ xlm b;
    final /* synthetic */ Context c;
    final /* synthetic */ int d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xky(fcxy fcxyVar, xlm xlmVar, Context context, int i) {
        super(2, fcxyVar);
        this.b = xlmVar;
        this.c = context;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xky) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
    
        if (r11 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d3, code lost:
    
        if (defpackage.fdin.a(r1, r3, r10) != r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00da, code lost:
    
        return r0;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z = true;
        fctl.b(obj);
        if (i == 0) {
            xlm xlmVar = this.b;
            AudioManager audioManager = xlmVar.f;
            if (audioManager.getMode() == 2 || audioManager.getMode() == 3) {
                ekrw ekrwVarH = xlm.a.h();
                ekrwVarH.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/voice/VoiceInputUiAdapter$attemptBeginRecording$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 134, "VoiceInputUiAdapter.kt")).q("Cannot record audio while a call is in progress");
                fcyh fcyhVarA = eicg.a(xlmVar.b.hE());
                xkz xkzVar = new xkz(null, xlmVar, this.c);
                this.a = 1;
            } else if (xlmVar.g.n()) {
                fcsu fcsuVar = xlmVar.d;
                ((xmd) fcsuVar.b()).k = this.d;
                xmd xmdVar = (xmd) fcsuVar.b();
                this.a = 2;
                obj = xmdVar.a().f(this);
            } else {
                ekrw ekrwVarH2 = xlm.a.h();
                ekrwVarH2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/voice/VoiceInputUiAdapter$attemptBeginRecording$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 144, "VoiceInputUiAdapter.kt")).q("Record audio permission not granted yet");
                auvw.k(xlmVar.b, null, null, new xlj(xlmVar, this.c, null), 3);
            }
        } else if (i != 1) {
            Boolean bool = (Boolean) obj;
            if (!bool.booleanValue()) {
                ekrw ekrwVarJ = xlm.a.j();
                ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/voice/VoiceInputUiAdapter$attemptBeginRecording$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 152, "VoiceInputUiAdapter.kt")).q("Unable to start recording successfully");
            }
            if (bool.booleanValue()) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        xky xkyVar = new xky(fcxyVar, this.b, this.c, this.d);
        xkyVar.e = obj;
        return xkyVar;
    }
}
