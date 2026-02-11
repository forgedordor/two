package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class opv {
    public final opw a = new opw();
    private final feav b = new feaz();
    private int c = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        opt optVar;
        feav feavVar;
        if (fcxyVar instanceof opt) {
            optVar = (opt) fcxyVar;
            int i = optVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                optVar.c = i - Integer.MIN_VALUE;
            } else {
                optVar = new opt(this, fcxyVar);
            }
        }
        Object obj = optVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = optVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feav feavVar2 = this.b;
            optVar.d = (feaz) feavVar2;
            optVar.c = 1;
            if (feavVar2.b(optVar) == fcylVar) {
                return fcylVar;
            }
            feavVar = feavVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feavVar = optVar.d;
            fctl.b(obj);
        }
        try {
            List listA = this.a.a();
            int size = (this.c - listA.size()) + 1;
            ArrayList arrayList = new ArrayList(fcva.p(listA, 10));
            int i3 = 0;
            for (Object obj2 : listA) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    fcva.m();
                }
                arrayList.add(new fcvv(i3 + size, (osg) obj2));
                i3 = i4;
            }
            return arrayList;
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcvv fcvvVar, fcxy fcxyVar) throws Throwable {
        opu opuVar;
        feav feavVar;
        if (fcxyVar instanceof opu) {
            opuVar = (opu) fcxyVar;
            int i = opuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                opuVar.c = i - Integer.MIN_VALUE;
            } else {
                opuVar = new opu(this, fcxyVar);
            }
        }
        Object obj = opuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = opuVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.b;
            opuVar.d = fcvvVar;
            opuVar.e = (feaz) feavVar;
            opuVar.c = 1;
            if (feavVar.b(opuVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = opuVar.e;
            fcvv fcvvVar2 = opuVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            fcvvVar = fcvvVar2;
        }
        try {
            this.c = fcvvVar.a;
            opw opwVar = this.a;
            osg osgVar = (osg) fcvvVar.b;
            osgVar.getClass();
            opwVar.e = true;
            int i3 = 0;
            if (osgVar instanceof osd) {
                osd osdVar = (osd) osgVar;
                opwVar.d.c(osdVar.f);
                int iOrdinal = osdVar.b.ordinal();
                if (iOrdinal == 0) {
                    fcuq fcuqVar = opwVar.c;
                    fcuqVar.clear();
                    opwVar.b = osdVar.e;
                    opwVar.a = osdVar.d;
                    fcuqVar.addAll(osdVar.c);
                } else if (iOrdinal == 1) {
                    opwVar.a = osdVar.d;
                    List list = osdVar.c;
                    fcvy it = new fddo(list.size() - 1, 0, -1).iterator();
                    while (((fddp) it).a) {
                        opwVar.c.addFirst(list.get(it.a()));
                    }
                } else {
                    if (iOrdinal != 2) {
                        throw new fctg();
                    }
                    opwVar.b = osdVar.e;
                    opwVar.c.addAll(osdVar.c);
                }
            } else if (osgVar instanceof osb) {
                osb osbVar = (osb) osgVar;
                orz orzVar = opwVar.d;
                orr orrVar = osbVar.a;
                orzVar.d(orrVar, oro.b);
                int iOrdinal2 = orrVar.ordinal();
                if (iOrdinal2 == 1) {
                    opwVar.a = osbVar.d;
                    int iA = osbVar.a();
                    while (i3 < iA) {
                        opwVar.c.removeFirst();
                        i3++;
                    }
                } else {
                    if (iOrdinal2 != 2) {
                        throw new IllegalArgumentException("Page drop type must be prepend or append");
                    }
                    opwVar.b = osbVar.d;
                    int iA2 = osbVar.a();
                    while (i3 < iA2) {
                        opwVar.c.removeLast();
                        i3++;
                    }
                }
            } else {
                if (!(osgVar instanceof ose)) {
                    if (!(osgVar instanceof osf)) {
                        throw new fctg();
                    }
                    throw null;
                }
                opwVar.d.c(((ose) osgVar).a);
            }
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }
}
