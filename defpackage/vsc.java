package defpackage;

import android.view.MotionEvent;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vsc implements fdat {
    final /* synthetic */ vsk a;
    final /* synthetic */ long b;
    final /* synthetic */ long c;
    final /* synthetic */ boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vsc(vsk vskVar, long j, long j2, boolean z) {
        this.a = vskVar;
        this.b = j;
        this.c = j2;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        ics icsVarA;
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            vsk vskVar = this.a;
            djgb djgbVar = vskVar.a;
            hmlVar.v(1117670991);
            ico icoVar = ics.e;
            boolean zBooleanValue = ((Boolean) dljt.b(hmlVar).c.invoke()).booleanValue();
            long j = this.c;
            ics icsVarA2 = !zBooleanValue ? dkl.a(icoVar, j, ikj.a) : icoVar;
            if (djgbVar.f.e) {
                hmlVar.v(1849434622);
                Object objF = hmlVar.f();
                if (objF == hmk.a) {
                    objF = new fdap() { // from class: vsb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            MotionEvent motionEvent = (MotionEvent) obj3;
                            motionEvent.getClass();
                            cezn.a.b(motionEvent);
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF);
                }
                hmlVar.o();
                icsVarA2 = icsVarA2.a(isx.a(icoVar, (fdap) objF));
            }
            hmlVar.o();
            djdo.a(djgbVar, icsVarA2, null, hmlVar, 0, 4);
            dpdy dpdyVar = vskVar.b;
            dpzj dpzjVar = dpdyVar.a;
            long j2 = this.b;
            boolean z = this.d;
            hmlVar.v(-604179358);
            ics icsVarA3 = ((Boolean) dljt.b(hmlVar).c.invoke()).booleanValue() ? iex.a(icoVar, evn.c(28.0f, 28.0f, 0.0f, 0.0f)) : icoVar;
            hmlVar.v(-806348395);
            if (!(dpzjVar instanceof dpyw)) {
                hmlVar.v(-1806687287);
                boolean z2 = ((Boolean) dljt.b(hmlVar).c.invoke()).booleanValue() && !((dpzjVar instanceof dpzf) && ((dpzf) dpzjVar).a.a == dpxe.g);
                hmlVar.o();
                if (z2) {
                    hmlVar.v(-172646014);
                    icsVarA = dkl.a(icsVarA3, glz.a(hmlVar).F, ikj.a);
                    hmlVar.o();
                    hmlVar.o();
                } else {
                    hmlVar.v(-1806681588);
                    boolean zH = dljt.h(hmlVar);
                    hmlVar.o();
                    if (zH) {
                        hmlVar.v(-172527780);
                        icsVarA = dkl.a(icsVarA3, glz.a(hmlVar).J, ikj.a);
                        hmlVar.o();
                        hmlVar.o();
                    } else {
                        if (true == eotp.a("bugle.prevent_input_close_on_scroll", "bugle")) {
                            j = j2;
                        }
                        icsVarA = dkl.a(icsVarA3, j, ikj.a);
                        hmlVar.o();
                    }
                }
                if (z) {
                    icsVarA = icsVarA.a(icoVar.a(new ick("com.google.android.apps.messaging.conversation2.bottomcontent.hugoAnimation", fctx.a, vsi.a)));
                }
                hmlVar.o();
                dpdv.b(dpdyVar, icsVarA, false, hmlVar, 0);
            }
        }
        return fctx.a;
    }
}
