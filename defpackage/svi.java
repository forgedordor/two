package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class svi extends fcyz implements fdat {
    int a;
    final /* synthetic */ MessageId b;
    final /* synthetic */ svl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public svi(MessageId messageId, svl svlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = messageId;
        this.c = svlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((svi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ba, code lost:
    
        if (r9 != r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e1, code lost:
    
        if (r9 != r0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0138, code lost:
    
        if (r1.g(r9, r8) == r0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010e A[PHI: r9
      0x010e: PHI (r9v44 java.lang.Object) = (r9v39 java.lang.Object), (r9v0 java.lang.Object) binds: [B:49:0x010c, B:8:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean zBooleanValue;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            eksl ekslVar = (eksl) svl.a.h();
            MessageId messageId = this.b;
            ekslVar.t("Triggering manual transcription for %s", messageId.a());
            eiju eijuVarH = this.c.c.H(messageId);
            this.a = 1;
            obj = fdxs.c(eijuVarH, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                }
                return fctx.a;
            }
            fctl.b(obj);
            if (i != 3) {
                if (i == 4) {
                    aooe aooeVar = (aooe) obj;
                    if (aooeVar instanceof aoob) {
                        eksl ekslVar2 = (eksl) svl.a.h();
                        String strA = this.b.a();
                        aooa aooaVar = ((aoob) aooeVar).a;
                        ekslVar2.D("Retry for %s failed with reason %s", strA, aooaVar);
                        svl svlVar = this.c;
                        int iJ = svl.j(aooaVar);
                        this.a = 5;
                    }
                }
                return fctx.a;
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
                eksl ekslVar3 = (eksl) svl.a.h();
                MessageId messageId2 = this.b;
                ekslVar3.t("Retrying manual transcription for %s", messageId2.a());
                eiju eijuVarH2 = this.c.c.H(messageId2);
                this.a = 4;
                obj = fdxs.c(eijuVarH2, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        fctl.b(obj);
        aooe aooeVar2 = (aooe) obj;
        if (aooeVar2 instanceof aoob) {
            eksl ekslVar4 = (eksl) svl.a.h();
            String strA2 = this.b.a();
            aooa aooaVar2 = ((aoob) aooeVar2).a;
            ekslVar4.D("Manual transcription for %s failed with reason %s", strA2, aooaVar2);
            if (aooaVar2 instanceof aony) {
                svl svlVar2 = this.c;
                aont aontVar = ((aony) aooaVar2).a;
                this.a = 2;
                if (aontVar instanceof aonr) {
                    String str = ((aonr) aontVar).a;
                    if (fdbq.f(str, "com.google.android.googlequicksearchbox")) {
                        obj = svlVar2.c(this);
                    } else {
                        if (!fdbq.f(str, "com.google.android.tts")) {
                            throw new IllegalStateException("Unhandled SODA host app ".concat(str));
                        }
                        obj = svlVar2.e(this);
                    }
                } else {
                    if (!(aontVar instanceof aons)) {
                        throw new fctg();
                    }
                    String str2 = ((aons) aontVar).a;
                    if (fdbq.f(str2, "com.google.android.googlequicksearchbox")) {
                        obj = svlVar2.b(this);
                    } else {
                        if (!fdbq.f(str2, "com.google.android.tts")) {
                            throw new IllegalStateException("Unhandled SODA host app ".concat(str2));
                        }
                        obj = svlVar2.d(this);
                    }
                }
            } else {
                if (!(aooaVar2 instanceof aonz)) {
                    throw new fctg();
                }
                this.a = 3;
                obj = this.c.i((aonz) aooaVar2, this);
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new svi(this.b, this.c, fcxyVar);
    }
}
