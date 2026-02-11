package defpackage;

import android.accounts.Account;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class edwc extends fcyz implements fdat {
    int a;
    final /* synthetic */ edwi b;
    final /* synthetic */ Account c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public edwc(edwi edwiVar, Account account, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = edwiVar;
        this.c = account;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((edwc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d1, code lost:
    
        if (r3.b(r5, r7, r18) != r2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f7, code lost:
    
        if (r3.b(r4, r0, r18) == r2) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdlr fdlrVar;
        Object objA;
        fdlr fdlrVar2;
        edwi edwiVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.d;
            edwi edwiVar2 = this.b;
            edwiVar2.e.f(edwo.a);
            Account account = this.c;
            fdlr fdlrVarD = fdil.d(fdjxVar, null, null, new edwd(edwiVar2, account, null), 3);
            try {
                ecxv ecxvVar = edwiVar2.h;
                String str = ecxvVar.a;
                esmm esmmVar = ecxvVar.b;
                esox esoxVar = ecxvVar.d;
                fcyh fcyhVar = ecxvVar.c;
                ecxw ecxwVar = ecxw.a;
                String strY = fdgn.Y("oauth2:https://www.googleapis.com/auth/peopleapi.readwrite", 7);
                etxw etxwVar = etxw.o;
                etxwVar.getClass();
                ecxr ecxrVar = new ecxr(new ecxx(ecxwVar, str, strY, esmmVar, esoxVar, etxwVar, account), fcyhVar);
                etvf etvfVar = (etvf) etvg.a.createBuilder();
                etvfVar.getClass();
                etul etulVar = edwiVar2.c;
                etvfVar.copyOnWrite();
                etvg etvgVar = (etvg) etvfVar.instance;
                etvgVar.c = etulVar;
                etvgVar.b |= 1;
                etvfVar.copyOnWrite();
                etvg.a((etvg) etvfVar.instance);
                evsn evsnVarBuild = etvfVar.build();
                evsnVarBuild.getClass();
                this.d = fdlrVarD;
                this.a = 1;
                objA = fdin.a(ecxrVar.a, new ecxp(ecxrVar, new ecxs((etvg) evsnVarBuild, null), null), this);
                if (objA != fcylVar) {
                    fdlrVar2 = fdlrVarD;
                    final etvm etvmVar = (etvm) objA;
                    edwi edwiVar3 = this.b;
                    fdap fdapVar = new fdap() { // from class: edwa
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            etvm etvmVar2 = etvmVar;
                            edwn edwnVar = (edwn) obj2;
                            boolean z = etvmVar2.c;
                            etvj etvjVarB = etvj.b(etvmVar2.e);
                            if (etvjVarB == null) {
                                etvjVarB = etvj.MESSAGE_UNDEFINED;
                            }
                            etvjVarB.getClass();
                            return edwn.a(edwnVar, etvjVarB, etvmVar2.f, z, 71);
                        }
                    };
                    this.d = fdlrVar2;
                    this.a = 2;
                }
            } catch (Exception e) {
                e = e;
                fdlrVar = fdlrVarD;
                edwiVar = this.b;
                if (edwiVar.j.a()) {
                }
                return fctx.a;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
            } else {
                fdlrVar = (fdlr) this.d;
                try {
                    fctl.b(obj);
                } catch (Exception e2) {
                    e = e2;
                    edwiVar = this.b;
                    if (!edwiVar.j.a() || edwiVar.i.a()) {
                        ((ekrd) ((ekrd) edwi.a.i()).g(e).h("com/google/android/libraries/user/profile/quickeditor/data/ProfileRepositoryImpl$initializeProfileState$2", "invokeSuspend", 85, "ProfileRepositoryImpl.kt")).q("failed to initialize profile state");
                        edwiVar.e.f(new edwj(e));
                    } else {
                        fdap fdapVar2 = new fdap() { // from class: edwb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                return edwn.a((edwn) obj2, null, false, false, 127);
                            }
                        };
                        this.d = null;
                        this.a = 3;
                    }
                    return fctx.a;
                }
            }
            return fctx.a;
        }
        fdlrVar2 = (fdlr) this.d;
        try {
            fctl.b(obj);
            objA = obj;
            final etvm etvmVar2 = (etvm) objA;
            edwi edwiVar32 = this.b;
            fdap fdapVar3 = new fdap() { // from class: edwa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    etvm etvmVar22 = etvmVar2;
                    edwn edwnVar = (edwn) obj2;
                    boolean z = etvmVar22.c;
                    etvj etvjVarB = etvj.b(etvmVar22.e);
                    if (etvjVarB == null) {
                        etvjVarB = etvj.MESSAGE_UNDEFINED;
                    }
                    etvjVarB.getClass();
                    return edwn.a(edwnVar, etvjVarB, etvmVar22.f, z, 71);
                }
            };
            this.d = fdlrVar2;
            this.a = 2;
        } catch (Exception e3) {
            e = e3;
            fdlrVar = fdlrVar2;
            edwiVar = this.b;
            if (edwiVar.j.a()) {
                ((ekrd) ((ekrd) edwi.a.i()).g(e).h("com/google/android/libraries/user/profile/quickeditor/data/ProfileRepositoryImpl$initializeProfileState$2", "invokeSuspend", 85, "ProfileRepositoryImpl.kt")).q("failed to initialize profile state");
                edwiVar.e.f(new edwj(e));
            }
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        edwc edwcVar = new edwc(this.b, this.c, fcxyVar);
        edwcVar.d = obj;
        return edwcVar;
    }
}
