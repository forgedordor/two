package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fis {
    public static final fit a = new fit() { // from class: fim
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fit
        public final fil a(fjz fjzVar) {
            return new fil(fjzVar.i().b(fjzVar.i().c), fjzVar.f().b(fjzVar.f().d), fjzVar.o() == 1);
        }
    };
    public static final fit b = new fit() { // from class: fin
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fit
        public final fil a(fjz fjzVar) {
            return fis.a(fjzVar);
        }
    };
    public static final fit c = new fit() { // from class: fio
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fit
        public final fil a(fjz fjzVar) {
            return fiw.d(fjzVar, fiq.a);
        }
    };
    public static final fit d = new fit() { // from class: fip
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
        @Override // defpackage.fit
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final fil a(fjz fjzVar) {
            fik fikVar;
            fik fikVarC;
            fik fikVar2;
            fik fikVar3;
            fil filVarJ = fjzVar.j();
            if (filVarJ == null) {
                return fis.a(fjzVar);
            }
            if (fjzVar.l()) {
                fikVar = filVarJ.a;
                fikVarC = fiw.c(fjzVar, fjzVar.i(), fikVar);
                fikVar3 = filVarJ.b;
                fikVar2 = fikVarC;
            } else {
                fikVar = filVarJ.b;
                fikVarC = fiw.c(fjzVar, fjzVar.f(), fikVar);
                fikVar2 = filVarJ.a;
                fikVar3 = fikVarC;
            }
            if (fdbq.f(fikVarC, fikVar)) {
                return filVarJ;
            }
            boolean z = false;
            fil filVar = new fil(fikVar2, fikVar3, fjzVar.o() == 1 || (fjzVar.o() == 3 && fikVar2.a > fikVar3.a));
            fik fikVar4 = filVar.b;
            fik fikVar5 = filVar.a;
            if (fikVar5.b == fikVar4.b) {
                if (fikVar5.a == fikVar4.a) {
                    String strD = fjzVar.e().d();
                    if (fjzVar.b() <= 1 && fjzVar.j() != null && strD.length() != 0) {
                        fij fijVarE = fjzVar.e();
                        String strD2 = fijVarE.d();
                        int i = fijVarE.c;
                        int length = strD2.length();
                        if (i == 0) {
                            int iA = fba.a(strD2, 0);
                            return fjzVar.l() ? fil.a(filVar, fiw.b(fikVar5, fijVarE, iA), null, true, 2) : fil.a(filVar, null, fiw.b(fikVar4, fijVarE, iA), false, 1);
                        }
                        if (i == length) {
                            int iB = fba.b(strD2, length);
                            return fjzVar.l() ? fil.a(filVar, fiw.b(fikVar5, fijVarE, iB), null, false, 2) : fil.a(filVar, null, fiw.b(fikVar4, fijVarE, iB), true, 1);
                        }
                        fil filVarJ2 = fjzVar.j();
                        if (filVarJ2 != null && filVarJ2.c) {
                            z = true;
                        }
                        int iB2 = fjzVar.l() ^ z ? fba.b(strD2, i) : fba.a(strD2, i);
                        return fjzVar.l() ? fil.a(filVar, fiw.b(fikVar5, fijVarE, iB2), null, z, 2) : fil.a(filVar, null, fiw.b(fikVar4, fijVarE, iB2), z, 1);
                    }
                }
            } else {
                boolean z2 = filVar.c;
                if ((true != z2 ? fikVar4 : fikVar5).a == 0) {
                    if (fjzVar.g().a() == (true != z2 ? fikVar5 : fikVar4).a) {
                        final fdce fdceVar = new fdce();
                        fdceVar.a = true;
                        fjzVar.k(new fdap() { // from class: fkb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                if (((fij) obj).d().length() > 0) {
                                    fdceVar.a = false;
                                }
                                return fctx.a;
                            }
                        });
                        if (fdceVar.a) {
                        }
                    }
                }
            }
            return filVar;
        }
    };

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fil a(fjz fjzVar) {
        return fiw.d(fjzVar, fir.a);
    }
}
