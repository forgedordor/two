package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fjw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ics a(ics icsVar, fic ficVar, fbh fbhVar) {
        return itf.c(icsVar, ficVar, fbhVar, new fjs(ficVar, fbhVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ics b(ics icsVar, fdap fdapVar) {
        return itf.a(icsVar, 8675309, new fjv(fdapVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:26:0x0034 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(ire ireVar, fcxy fcxyVar) throws Throwable {
        fjp fjpVar;
        int size;
        int i;
        if (fcxyVar instanceof fjp) {
            fjpVar = (fjp) fcxyVar;
            int i2 = fjpVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fjpVar.c = i2 - Integer.MIN_VALUE;
            } else {
                fjpVar = new fjp(fcxyVar);
            }
        }
        Object objR = fjpVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = fjpVar.c;
        if (i3 == 0) {
            fctl.b(objR);
            iru iruVar = iru.b;
            fjpVar.a = ireVar;
            fjpVar.c = 1;
            objR = ireVar.r(iruVar, fjpVar);
            ireVar = ireVar;
            if (objR == fcylVar) {
            }
            irs irsVar = (irs) objR;
            List list = irsVar.a;
            size = list.size();
            i = 0;
            while (i < size) {
            }
            return irsVar;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = fjpVar.a;
        fctl.b(objR);
        ireVar = obj;
        irs irsVar2 = (irs) objR;
        List list2 = irsVar2.a;
        size = list2.size();
        i = 0;
        while (i < size) {
            if (irt.d((ise) list2.get(i))) {
                i++;
            } else {
                iru iruVar2 = iru.b;
                fjpVar.a = ireVar;
                fjpVar.c = 1;
                objR = ireVar.r(iruVar2, fjpVar);
                ireVar = ireVar;
                if (objR == fcylVar) {
                    return fcylVar;
                }
                irs irsVar22 = (irs) objR;
                List list22 = irsVar22.a;
                size = list22.size();
                i = 0;
                while (i < size) {
                }
            }
        }
        return irsVar22;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r0v5, types: [fic, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ire, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(ire ireVar, fic ficVar, fhy fhyVar, irs irsVar, fcxy fcxyVar) throws Throwable {
        fjq fjqVar;
        final fdce fdceVar;
        fic ficVar2;
        int size;
        ire ireVar2 = ireVar;
        final fic ficVar3 = ficVar;
        if (fcxyVar instanceof fjq) {
            fjqVar = (fjq) fcxyVar;
            int i = fjqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fjqVar.d = i - Integer.MIN_VALUE;
            } else {
                fjqVar = new fjq(fcxyVar);
            }
        }
        Object objJ = fjqVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = fjqVar.d;
        int i3 = 0;
        if (i2 == 0) {
            fctl.b(objJ);
            ise iseVar = fhyVar.c;
            List list = irsVar.a;
            ise iseVar2 = (ise) list.get(0);
            if (iseVar != null) {
                long j = iseVar2.b - iseVar.b;
                jou jouVar = fhyVar.a;
                if (j >= jouVar.e() || !f(jouVar, iseVar, iseVar2)) {
                    fhyVar.b = 1;
                } else {
                    fhyVar.b++;
                }
                fhyVar.c = iseVar2;
                ise iseVar3 = (ise) list.get(0);
                int i4 = fhyVar.b;
                final fit fitVar = i4 != 1 ? i4 != 2 ? fis.c : fis.b : fis.a;
                if (ficVar3.c(iseVar3.c, fitVar)) {
                    fdceVar = new fdce();
                    fdceVar.a = true ^ fdbq.f(fitVar, fis.a);
                    long j2 = iseVar3.a;
                    fdap fdapVar = new fdap() { // from class: fjo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ise iseVar4 = (ise) obj;
                            if (ficVar3.b(iseVar4.c, fitVar)) {
                                fdce fdceVar2 = fdceVar;
                                iseVar4.b();
                                fdceVar2.a = true;
                            }
                            return fctx.a;
                        }
                    };
                    fjqVar.a = ireVar2;
                    fjqVar.b = ficVar3;
                    fjqVar.e = fdceVar;
                    fjqVar.d = 2;
                    objJ = duh.j(ireVar2, j2, fdapVar, fjqVar);
                    ficVar2 = ficVar3;
                    if (objJ == fcylVar) {
                        return fcylVar;
                    }
                    if (((Boolean) objJ).booleanValue()) {
                        List list2 = ireVar2.p().a;
                        size = list2.size();
                        while (i3 < size) {
                        }
                    }
                    ficVar2.a();
                }
            }
        } else if (i2 == 1) {
            ?? r0 = fjqVar.b;
            ?? r1 = fjqVar.a;
            fctl.b(objJ);
            if (((Boolean) objJ).booleanValue()) {
                List list3 = r1.p().a;
                int size2 = list3.size();
                while (i3 < size2) {
                    ise iseVar4 = (ise) list3.get(i3);
                    if (irt.e(iseVar4)) {
                        iseVar4.b();
                    }
                    i3++;
                }
            }
            r0.a();
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdce fdceVar2 = fjqVar.e;
            Object obj = fjqVar.b;
            Object obj2 = fjqVar.a;
            fctl.b(objJ);
            fdceVar = fdceVar2;
            ireVar2 = obj2;
            ficVar2 = obj;
            if (((Boolean) objJ).booleanValue() && fdceVar.a) {
                List list22 = ireVar2.p().a;
                size = list22.size();
                while (i3 < size) {
                    ise iseVar5 = (ise) list22.get(i3);
                    if (irt.e(iseVar5)) {
                        iseVar5.b();
                    }
                    i3++;
                }
            }
            ficVar2.a();
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        if (r11 != r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(ire ireVar, fbh fbhVar, irs irsVar, fcxy fcxyVar) throws Throwable {
        fjt fjtVar;
        ise iseVar;
        final fbh fbhVar2;
        ire ireVar2;
        fbh fbhVar3;
        ire ireVar3;
        if (fcxyVar instanceof fjt) {
            fjtVar = (fjt) fcxyVar;
            int i = fjtVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fjtVar.d = i - Integer.MIN_VALUE;
            } else {
                fjtVar = new fjt(fcxyVar);
            }
        }
        Object objF = fjtVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = fjtVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objF);
                iseVar = (ise) fcva.N(irsVar.a);
                long j = iseVar.a;
                fjtVar.a = ireVar;
                fjtVar.b = fbhVar;
                fjtVar.e = iseVar;
                fjtVar.d = 1;
                objF = duh.f(ireVar, j, fjtVar);
                ireVar2 = ireVar;
                fbhVar2 = fbhVar;
                if (objF == fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = fjtVar.b;
                Object obj2 = fjtVar.a;
                fctl.b(objF);
                ireVar3 = obj2;
                fbhVar3 = obj;
                if (((Boolean) objF).booleanValue()) {
                    List list = ireVar3.p().a;
                    int size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ise iseVar2 = (ise) list.get(i3);
                        if (irt.e(iseVar2)) {
                            iseVar2.b();
                        }
                    }
                    fbhVar3.d();
                } else {
                    fbhVar3.a();
                }
                return fctx.a;
            }
            ise iseVar3 = fjtVar.e;
            Object obj3 = fjtVar.b;
            Object obj4 = fjtVar.a;
            fctl.b(objF);
            iseVar = iseVar3;
            ireVar2 = obj4;
            fbhVar2 = obj3;
            ise iseVar4 = (ise) objF;
            if (iseVar4 != null && f(ireVar2.q(), iseVar, iseVar4)) {
                fbhVar2.c(iseVar4.c);
                long j2 = iseVar4.a;
                fdap fdapVar = new fdap() { // from class: fjn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj5) {
                        ise iseVar5 = (ise) obj5;
                        fbhVar2.b(irt.a(iseVar5));
                        iseVar5.b();
                        return fctx.a;
                    }
                };
                fjtVar.a = ireVar2;
                fjtVar.b = fbhVar2;
                fjtVar.e = null;
                fjtVar.d = 2;
                objF = duh.j(ireVar2, j2, fdapVar, fjtVar);
                ireVar3 = ireVar2;
                fbhVar3 = fbhVar2;
            }
            return fctx.a;
        } catch (CancellationException e) {
            fbhVar.a();
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean f(jou jouVar, ise iseVar, ise iseVar2) {
        return ihs.a(ihs.d(iseVar.c, iseVar2.c)) < duh.a(jouVar, iseVar.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean g(irs irsVar) {
        List list = irsVar.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!ita.b(((ise) list.get(i)).i, 2)) {
                return false;
            }
        }
        return true;
    }
}
