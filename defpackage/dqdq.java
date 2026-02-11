package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dqdq extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ dqee c;
    final /* synthetic */ dqbw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqdq(dqee dqeeVar, dqbw dqbwVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = dqeeVar;
        this.d = dqbwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (r13 != r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
    
        if (r2.b(r13, r1, r12) == r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ec, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dojp dojpVarH;
        dnhn dnhnVar;
        dnhn dnhnVar2;
        dnhn dnhnVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            dqee dqeeVar = this.c;
            dnhr dnhrVar = dqeeVar.i;
            dnhn dnhnVarL = dnhrVar != null ? dnhrVar.l(dqee.b, doia.a) : null;
            dqdp dqdpVar = (dqdp) dqeeVar.m.c();
            if (!(dqdpVar instanceof dqdn)) {
                if (!(dqdpVar instanceof dqdo)) {
                    if (!(dqdpVar instanceof dqdm) && !(dqdpVar instanceof dqdl)) {
                        throw new fctg();
                    }
                    ((ekrd) dqee.a.j().h("com/google/android/libraries/compose/voice/recorder/VoiceRecordingManager$attachRecording$2", "invokeSuspend", 194, "VoiceRecordingManager.kt")).t("Cannot attach recording while in state '%s'", dqdpVar);
                    dnhnVar = dnhnVarL;
                    dojpVarH = null;
                    dnhnVar2 = dnhnVar;
                    dqee dqeeVar2 = this.c;
                    if (dojpVarH == null) {
                    }
                    this.c.j();
                    return fctx.a;
                }
                dojpVarH = ((dqdo) dqdpVar).a;
                dnhnVar2 = dnhnVarL;
                dqee dqeeVar22 = this.c;
                if (dojpVarH == null) {
                    ((ekrd) dqee.a.h().h("com/google/android/libraries/compose/voice/recorder/VoiceRecordingManager$attachRecording$2", "invokeSuspend", BasePaymentResult.ERROR_REQUEST_FAILED, "VoiceRecordingManager.kt")).q("Not attaching null audio file");
                } else {
                    dqdk dqdkVar = dqeeVar22.e;
                    Duration duration = dojpVarH.e;
                    Duration duration2 = dqdkVar.e;
                    if (duration.compareTo(duration2) >= 0) {
                        ((ekrd) dqee.a.e().h("com/google/android/libraries/compose/voice/recorder/VoiceRecordingManager$attachRecording$2", "invokeSuspend", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "VoiceRecordingManager.kt")).q("Attaching audio file");
                        dnhq dnhqVar = dqeeVar22.g;
                        dqbw dqbwVarA = this.d;
                        if (dqbwVarA != null) {
                            dqcf dqcfVarA = dqby.a(dojpVarH.f);
                            if (dqcfVarA == null) {
                                dojpVarH = dojp.h(dojpVarH, dqbwVarA);
                            } else {
                                if ((dqbwVarA.b & 2) == 0) {
                                    dqbv dqbvVar = (dqbv) dqbwVarA.toBuilder();
                                    dqbvVar.getClass();
                                    dqbx.b(dqcfVarA, dqbvVar);
                                    dqbwVarA = dqbx.a(dqbvVar);
                                }
                                dojpVarH = dojp.h(dojpVarH, dqbwVarA);
                            }
                        }
                        this.a = null;
                        this.b = 2;
                    } else if (duration.compareTo(duration2) < 0) {
                        ((ekrd) dqee.a.h().h("com/google/android/libraries/compose/voice/recorder/VoiceRecordingManager$attachRecording$2", "invokeSuspend", 211, "VoiceRecordingManager.kt")).s("Discarding voice message less than %s second(s) long.", duration2.getSeconds());
                        Uri uri = Uri.parse(dojpVarH.b);
                        uri.getClass();
                        dqeeVar22.i(uri);
                        dqdj dqdjVar = dqdkVar.c;
                        int seconds = (int) duration2.getSeconds();
                        xmd xmdVar = (xmd) dqdjVar;
                        String quantityString = xmdVar.b.getResources().getQuantityString(R.plurals.toast_discard_minimum_recording, seconds, Integer.valueOf(seconds));
                        quantityString.getClass();
                        auvw.k(xmdVar.a, null, null, new xlw(xmdVar, quantityString, null), 3);
                    }
                }
                this.c.j();
                return fctx.a;
            }
            this.a = dnhnVarL;
            this.b = 1;
            obj = dqeeVar.h(false, this);
            dnhnVar3 = dnhnVarL;
        } else {
            if (i != 1) {
                fctl.b(obj);
                this.c.j();
                return fctx.a;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            dnhnVar3 = obj2;
        }
        Uri uri2 = (Uri) obj;
        dnhnVar = dnhnVar3;
        if (uri2 != null) {
            dojpVarH = this.c.a(uri2);
            dnhnVar2 = dnhnVar3;
        } else {
            dojpVarH = null;
            dnhnVar2 = dnhnVar;
        }
        dqee dqeeVar222 = this.c;
        if (dojpVarH == null) {
        }
        this.c.j();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new dqdq(this.c, this.d, (fcxy) obj).b(fctx.a);
    }
}
