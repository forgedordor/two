package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class emt implements ixx {
    private boolean a;
    private final List b = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final /* synthetic */ ics a(ics icsVar) {
        return icn.a(this, icsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final /* synthetic */ Object b(Object obj, fdat fdatVar) {
        return icp.a(this, obj, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final /* synthetic */ boolean c(fdap fdapVar) {
        return icp.b(this, fdapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        ems emsVar;
        fdci fdciVar;
        Throwable th;
        if (fcxyVar instanceof ems) {
            emsVar = (ems) fcxyVar;
            int i = emsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                emsVar.c = i - Integer.MIN_VALUE;
            } else {
                emsVar = new ems(this, fcxyVar);
            }
        }
        Object obj = emsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = emsVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!this.a) {
                fdci fdciVar2 = new fdci();
                try {
                    emsVar.d = fdciVar2;
                    emsVar.c = 1;
                    fdiu fdiuVar = new fdiu(fcym.c(emsVar), 1);
                    fdiuVar.B();
                    fdciVar2.a = fdiuVar;
                    this.b.add(fdiuVar);
                    if (fdiuVar.m() == fcylVar) {
                        return fcylVar;
                    }
                    fdciVar = fdciVar2;
                    List list = this.b;
                    Object obj2 = fdciVar.a;
                    fdcm.f(list);
                    list.remove(obj2);
                } catch (Throwable th2) {
                    fdciVar = fdciVar2;
                    th = th2;
                    List list2 = this.b;
                    Object obj3 = fdciVar.a;
                    fdcm.f(list2);
                    list2.remove(obj3);
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = emsVar.d;
            try {
                fctl.b(obj);
                List list3 = this.b;
                Object obj22 = fdciVar.a;
                fdcm.f(list3);
                list3.remove(obj22);
            } catch (Throwable th3) {
                th = th3;
                List list22 = this.b;
                Object obj32 = fdciVar.a;
                fdcm.f(list22);
                list22.remove(obj32);
                throw th;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixx
    public final void e() {
        if (this.a) {
            return;
        }
        this.a = true;
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((fcxy) list.get(i)).w(fctx.a);
        }
        list.clear();
    }
}
