package defpackage;

import android.view.MotionEvent;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dips implements fdau {
    final /* synthetic */ dipk a;
    final /* synthetic */ fddm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dips(dipk dipkVar, fddm fddmVar) {
        this.a = dipkVar;
        this.b = fddmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        ics icsVar = (ics) obj;
        hml hmlVar = (hml) obj2;
        ((Number) obj3).intValue();
        icsVar.getClass();
        hmlVar.v(1451363959);
        hmlVar.v(1849434622);
        Object objF = hmlVar.f();
        Object obj4 = hmk.a;
        if (objF == obj4) {
            objF = new itc();
            hmlVar.y(objF);
        }
        final itc itcVar = (itc) objF;
        hmlVar.o();
        hmlVar.v(-1746271574);
        final dipk dipkVar = this.a;
        boolean zD = hmlVar.D(dipkVar);
        final fddm fddmVar = this.b;
        boolean zD2 = zD | hmlVar.D(fddmVar) | hmlVar.F(itcVar);
        Object objF2 = hmlVar.f();
        if (zD2 || objF2 == obj4) {
            objF2 = new fdap() { // from class: dipr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
                
                    if (r2 != 3) goto L20;
                 */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
                @Override // defpackage.fdap
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj5) {
                    MotionEvent motionEvent = (MotionEvent) obj5;
                    motionEvent.getClass();
                    dipk dipkVar2 = dipkVar;
                    boolean z = false;
                    if (dipkVar2 != null) {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            fddm fddmVar2 = fddmVar;
                            if (fddmVar2 != null && fddmVar2.d(Float.valueOf(motionEvent.getX()))) {
                                itc itcVar2 = itcVar;
                                dipkVar2.b.invoke(Float.valueOf((motionEvent.getX() - ((Number) fddmVar2.c()).floatValue()) / (((Number) fddmVar2.b()).floatValue() - ((Number) fddmVar2.c()).floatValue())));
                                itcVar2.a(true);
                                z = true;
                            }
                        } else {
                            if (action != 1) {
                                if (action != 2) {
                                }
                            }
                            dipkVar2.c.invoke();
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            };
            hmlVar.y(objF2);
        }
        hmlVar.o();
        ics icsVarB = isx.b(icsVar, itcVar, (fdap) objF2);
        hmlVar.o();
        return icsVarB;
    }
}
