package defpackage;

import android.content.Context;
import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.R;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctgb implements ctfq {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final efwo f;
    public final fcsu g;
    public boolean h;
    public boolean i;
    public boolean j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fdjx n;
    private final fcyh o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctgb(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, efwo efwoVar, fcsu fcsuVar9, fdjx fdjxVar, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        efwoVar.getClass();
        fcsuVar9.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        this.a = fcsuVar;
        this.k = fcsuVar2;
        this.b = fcsuVar3;
        this.c = fcsuVar4;
        this.d = fcsuVar5;
        this.l = fcsuVar6;
        this.e = fcsuVar7;
        this.m = fcsuVar8;
        this.f = efwoVar;
        this.g = fcsuVar9;
        this.n = fdjxVar;
        this.o = fcyhVar;
        auvw.k(fdjxVar, fcyhVar, null, new ctfz(this, null), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e8, code lost:
    
        if (((defpackage.crxn) r0.a.b()).b() == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0100, code lost:
    
        if (((java.lang.Boolean) r0).booleanValue() != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0103, code lost:
    
        r4.a.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0108, code lost:
    
        return;
     */
    @Override // defpackage.ctfq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final ctfs ctfsVar) throws IOException {
        cczi ccziVar = crtr.a;
        ejxr ejxrVar = crtr.U;
        if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
            if (!this.j || !ctfsVar.d || ctfsVar.f || ctfsVar.e || ctfsVar.h) {
                ctfsVar.a.invoke();
                return;
            }
        } else if (!this.h || !ctfsVar.d || ctfsVar.f || ctfsVar.e || ctfsVar.h) {
            ctfsVar.a.invoke();
            return;
        }
        if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
            if (this.i && ((Boolean) ((cczi) crtr.p.get()).e()).booleanValue()) {
                ((csdg) this.k.b()).a(ctfsVar.b, ctfsVar.c);
            }
        } else if (((Boolean) ((cczi) crtr.p.get()).e()).booleanValue()) {
            ((csdg) this.k.b()).a(ctfsVar.b, ctfsVar.c);
        }
        ctfp ctfpVar = (ctfp) this.l.b();
        if ((!ctfsVar.g && !ctfsVar.i) || !((Boolean) crtr.r.e()).booleanValue()) {
            if (!crxi.a()) {
                Object objE = ((cczi) crtr.q.get()).e();
                objE.getClass();
            } else if (!((Boolean) ((cczi) crtr.q.get()).e()).booleanValue()) {
            }
        }
        ((ahax) this.m.b()).d(true, new fdap() { // from class: ctft
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) throws IOException {
                final ahat ahatVar = (ahat) obj;
                ahatVar.getClass();
                final ctgb ctgbVar = this.a;
                final ctfs ctfsVar2 = ctfsVar;
                if (ctfsVar2.i) {
                    ctgbVar.b(3);
                } else {
                    if (!ctfsVar2.g) {
                        boolean zB = ((crxn) ctgbVar.e.b()).b();
                        if (zB) {
                            ctgbVar.b(7);
                        } else {
                            ctgbVar.b(1);
                        }
                        final fdci fdciVar = new fdci();
                        String string = crxi.a() ? ((Context) ctgbVar.a.b()).getString(R.string.safety_check_dialog_title_2025_03_14) : ((Context) ctgbVar.a.b()).getString(R.string.safety_check_dialog_title);
                        string.getClass();
                        fdciVar.a = new djmn(string, fcvo.a, null, crxi.a() ? (!zB || ((Boolean) ((cczi) crtr.q.get()).e()).booleanValue()) ? ((Context) ctgbVar.a.b()).getString(R.string.safety_check_dialog_message_2025_03_14) : ((Context) ctgbVar.a.b()).getString(R.string.safety_check_dialog_aapm_enabled_message_2025_03_14) : ((Context) ctgbVar.a.b()).getString(R.string.safety_check_dialog_message), null, null, null, null, null, 500);
                        final fdci fdciVar2 = new fdci();
                        fcsu fcsuVar = ctgbVar.a;
                        String string2 = ((Context) fcsuVar.b()).getString(R.string.safety_check_dialog_checkbox_title);
                        string2.getClass();
                        fdciVar2.a = new djwc(string2, ((Context) fcsuVar.b()).getString(R.string.safety_check_dialog_checkbox_message), null, false, false, null, ibw.m, Alert.DURATION_SHOW_INDEFINITELY, 52);
                        fdciVar2.a = djwc.a((djwc) fdciVar2.a, null, null, null, false, new fdae() { // from class: ctfv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                fdci fdciVar3 = fdciVar2;
                                fdciVar3.a = djwc.a((djwc) fdciVar3.a, null, null, null, !r2.d, null, null, 247);
                                fdci fdciVar4 = fdciVar;
                                djmn djmnVar = (djmn) fdciVar4.a;
                                final ctgb ctgbVar2 = ctgbVar;
                                String string3 = ((Context) ctgbVar2.a.b()).getString(R.string.safety_check_dialog_positive);
                                string3.getClass();
                                boolean z = ((djwc) fdciVar3.a).d;
                                final ahat ahatVar2 = ahatVar;
                                final ctfs ctfsVar3 = ctfsVar2;
                                fdciVar4.a = djmn.b(djmnVar, null, fcva.b(fdciVar3.a), null, null, new dktq(string3, z, new fdae() { // from class: ctfu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ctgb ctgbVar3 = ctgbVar2;
                                        if (((crxn) ctgbVar3.e.b()).b()) {
                                            ctgbVar3.b(8);
                                        } else {
                                            ctgbVar3.b(4);
                                        }
                                        ctfs ctfsVar4 = ctfsVar3;
                                        ahatVar2.a();
                                        ctfsVar4.a.invoke();
                                        return fctx.a;
                                    }
                                }), null, 381);
                                ahatVar2.b((dktt) fdciVar4.a);
                                return fctx.a;
                            }
                        }, null, 215);
                        djmn djmnVar = (djmn) fdciVar.a;
                        String string3 = ((Context) fcsuVar.b()).getString(android.R.string.cancel);
                        string3.getClass();
                        dktq dktqVar = new dktq(string3, new fdae() { // from class: ctfw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ahatVar.a();
                                return fctx.a;
                            }
                        });
                        String string4 = ((Context) fcsuVar.b()).getString(R.string.safety_check_dialog_positive);
                        string4.getClass();
                        fdciVar.a = djmn.b(djmnVar, null, fcva.b(fdciVar2.a), null, dktqVar, new dktq(string4, false, new fdae() { // from class: ctfx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }), null, 317);
                        return (djmy) fdciVar.a;
                    }
                    ctgbVar.b(2);
                }
                fcsu fcsuVar2 = ctgbVar.a;
                djrr djrrVar = djrr.dq;
                String string5 = ((Context) fcsuVar2.b()).getString(R.string.safe_url_dialog_spam_folder_title);
                String string6 = ((Context) fcsuVar2.b()).getString(R.string.safe_url_dialog_spam_folder_message);
                string6.getClass();
                String string7 = ((Context) fcsuVar2.b()).getString(android.R.string.cancel);
                string7.getClass();
                return new djmj(string6, null, djrrVar, string5, false, true, new dktq(string7, new fdae() { // from class: ctfy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return fctx.a;
                    }
                }), null, null, 402);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        auvw.k(this.n, this.o, null, new ctga(this, i, null), 2);
    }
}
