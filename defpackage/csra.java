package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csra extends fcyz implements fdat {
    int a;
    final /* synthetic */ felv b;
    final /* synthetic */ ParticipantsTable.BindData c;
    final /* synthetic */ csrb d;
    final /* synthetic */ csoc e;
    final /* synthetic */ List f;
    final /* synthetic */ csrn g;
    final /* synthetic */ eykc h;
    Object i;
    final /* synthetic */ cspj j;
    private /* synthetic */ Object k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csra(fcxy fcxyVar, felv felvVar, ParticipantsTable.BindData bindData, csrb csrbVar, csoc csocVar, List list, csrn csrnVar, cspj cspjVar, eykc eykcVar) {
        super(2, fcxyVar);
        this.b = felvVar;
        this.c = bindData;
        this.d = csrbVar;
        this.e = csocVar;
        this.f = list;
        this.g = csrnVar;
        this.j = cspjVar;
        this.h = eykcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csra) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00de A[PHI: r0 r1 r2
      0x00de: PHI (r0v17 ezsn) = (r0v34 ezsn), (r0v35 ezsn) binds: [B:39:0x00dc, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r1v6 csql) = (r1v5 csql), (r1v14 csql) binds: [B:39:0x00dc, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r2v11 java.lang.Object) = (r2v10 java.lang.Object), (r2v19 java.lang.Object) binds: [B:39:0x00dc, B:13:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0144  */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.io.Closeable] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object objN;
        csql csqlVar;
        Object objE;
        ezsn ezsnVar;
        eieu eieuVarH;
        Throwable th;
        Object objA;
        eieu eieuVar;
        Throwable th2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            if (!fcwm.d(felv.USER_MARKED_AS_SPAM, felv.USER_MARKED_AS_NOT_SPAM, felv.DEVICE_SPAM_SIGNAL).contains(this.b)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (this.c.T() == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            csrb csrbVar = this.d;
            this.a = 1;
            objC = csrbVar.c(false, this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                csql csqlVar2 = (csql) this.k;
                fctl.b(obj);
                csqlVar = csqlVar2;
                objN = obj;
                csrb csrbVar2 = this.d;
                ezsn ezsnVar2 = (ezsn) objN;
                String str = csqlVar.c.c;
                str.getClass();
                eykc eykcVar = this.h;
                this.k = csqlVar;
                this.i = ezsnVar2;
                this.a = 3;
                objE = csrbVar2.e(ezsnVar2, str, eykcVar, this);
                ezsnVar = ezsnVar2;
                if (objE != fcylVar) {
                    ezsl ezslVar = (ezsl) ezso.a.createBuilder();
                    ezslVar.getClass();
                    eyka.c(csqlVar.b, ezslVar);
                    eyka.d(csqlVar.c, ezslVar);
                    eyka.b((String) objE, ezslVar);
                    eyka.e(csqlVar.d, ezslVar);
                    DesugarCollections.unmodifiableList(((ezso) ezslVar.instance).g).getClass();
                    eyka.f(ezsnVar, ezslVar);
                    eyka.h(ezslVar);
                    ezso ezsoVarA = eyka.a(ezslVar);
                    if (eicg.b(u())) {
                    }
                }
                return fcylVar;
            }
            if (i != 3) {
                ?? r1 = (Closeable) this.k;
                try {
                    fctl.b(obj);
                    objA = obj;
                    th = null;
                    eieuVar = r1;
                    fczl.a(eieuVar, th);
                    return objA;
                } catch (Throwable th3) {
                    th = th3;
                    eieuVarH = r1;
                    th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        fczl.a(eieuVarH, th2);
                        throw th4;
                    }
                }
            }
            ?? r0 = this.i;
            csqlVar = (csql) this.k;
            fctl.b(obj);
            objE = obj;
            ezsnVar = r0;
            ezsl ezslVar2 = (ezsl) ezso.a.createBuilder();
            ezslVar2.getClass();
            eyka.c(csqlVar.b, ezslVar2);
            eyka.d(csqlVar.c, ezslVar2);
            eyka.b((String) objE, ezslVar2);
            eyka.e(csqlVar.d, ezslVar2);
            DesugarCollections.unmodifiableList(((ezso) ezslVar2.instance).g).getClass();
            eyka.f(ezsnVar, ezslVar2);
            eyka.h(ezslVar2);
            ezso ezsoVarA2 = eyka.a(ezslVar2);
            if (eicg.b(u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieuVarH = eiiy.h("TachyonSpamGrpc#getUrlSpamState#sendSpamReport#addSpamSignalV2");
            try {
                csrc csrcVar = (csrc) this.d.c.b();
                eyjy eyjyVar = csqlVar.a;
                this.k = eieuVarH;
                th = null;
                this.i = null;
                this.a = 4;
                objA = csrcVar.a(eyjyVar, ezsoVarA2, this);
                if (objA != fcylVar) {
                    eieuVar = eieuVarH;
                    fczl.a(eieuVar, th);
                    return objA;
                }
                return fcylVar;
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
        fctl.b(obj);
        objC = obj;
        csql csqlVar3 = (csql) objC;
        if (csqlVar3 == null) {
            return null;
        }
        csrb csrbVar3 = this.d;
        csoc csocVar = this.e;
        ezol ezolVarA = csrbVar3.a((csocVar == null || !csds.a().booleanValue()) ? this.c.T() : csocVar.f());
        felv felvVar = this.b;
        ParticipantsTable.BindData bindData = this.c;
        List list = this.f;
        csrn csrnVar = this.g;
        cspj cspjVar = this.j;
        eykc eykcVar2 = this.h;
        Integer num = cspjVar != null ? new Integer(cspjVar.g) : null;
        ezol ezolVar = csqlVar3.c;
        this.k = csqlVar3;
        this.a = 2;
        objN = csrbVar3.n(felvVar, bindData, csocVar, list, csrnVar, ezolVar, ezolVarA, cspjVar, eykcVar2, num, this);
        if (objN != fcylVar) {
            csqlVar = csqlVar3;
            csrb csrbVar22 = this.d;
            ezsn ezsnVar22 = (ezsn) objN;
            String str2 = csqlVar.c.c;
            str2.getClass();
            eykc eykcVar3 = this.h;
            this.k = csqlVar;
            this.i = ezsnVar22;
            this.a = 3;
            objE = csrbVar22.e(ezsnVar22, str2, eykcVar3, this);
            ezsnVar = ezsnVar22;
            if (objE != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        csra csraVar = new csra(fcxyVar, this.b, this.c, this.d, this.e, this.f, this.g, this.j, this.h);
        csraVar.k = obj;
        return csraVar;
    }
}
