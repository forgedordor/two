package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahei extends fcyz implements fdau {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    /* synthetic */ Object f;
    /* synthetic */ Object g;
    final /* synthetic */ aher h;
    final /* synthetic */ chnc i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahei(aher aherVar, chnc chncVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.h = aherVar;
        this.i = chncVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        ahei aheiVar = new ahei(this.h, this.i, (fcxy) obj3);
        aheiVar.f = (aoer) obj;
        aheiVar.g = (ekgb) obj2;
        return aheiVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:27:0x00f6) to fix multi-entry loop: BACK_EDGE: B:27:0x00f6 -> B:28:0x00fa */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:0x00fa */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0096, code lost:
    
        if (defpackage.fdin.a(r8, r9, r13) != r0) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010b A[RETURN] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2, types: [aoer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00e0 -> B:23:0x00e7). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        aher aherVar;
        chnc chncVar;
        ?? r14;
        aher aherVar2;
        chnc chncVar2;
        Object obj2;
        Object obj3;
        ResolvedRecipient resolvedRecipient;
        int iE;
        Object obj4;
        boolean z;
        chnc chncVar3;
        Object obj5;
        ?? it;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        if (i == 0) {
            fctl.b(obj);
            Object obj6 = this.f;
            ekgb ekgbVar = (ekgb) this.g;
            ekrw ekrwVarH = aher.a.h();
            ekrwVarH.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/profile/sendingas/SendingAsUiAdapterImpl$recipientEligibleForFirstTimeShareFlow$4", "invokeSuspend", 159, "SendingAsUiAdapterImpl.kt")).q("Getting eligible recipients for first time share");
            aherVar = this.h;
            chncVar = this.i;
            it = ekgbVar.iterator();
            obj5 = obj6;
            if (it.hasNext()) {
            }
        } else if (i != 1) {
            Object obj7 = this.c;
            Object obj8 = this.b;
            ?? r5 = this.a;
            aher aherVar3 = (aher) this.g;
            Object obj9 = this.f;
            fctl.b(obj);
            chnc chncVar4 = r5;
            if (obj != antw.b) {
                r14 = obj9;
                chncVar3 = chncVar4;
                obj2 = obj8;
                obj3 = obj7;
                z = true;
            } else {
                r14 = obj9;
                aher aherVar4 = aherVar3;
                chnc chncVar5 = chncVar4;
                obj2 = obj8;
                obj3 = obj7;
                z = false;
                chncVar3 = chncVar5;
                aherVar3 = aherVar4;
            }
            if (!z) {
                it = obj2;
                aherVar = aherVar3;
                chncVar = chncVar3;
                obj5 = r14;
                if (it.hasNext()) {
                    return null;
                }
                Object next = it.next();
                ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) next;
                if (!aherVar.j.containsKey(resolvedRecipient2.F())) {
                    fcyh fcyhVarA = eicg.a(aherVar.f);
                    aheh ahehVar = new aheh(null, aherVar, resolvedRecipient2);
                    this.f = obj5;
                    this.g = aherVar;
                    this.a = chncVar;
                    this.b = it;
                    this.c = next;
                    this.d = resolvedRecipient2;
                    this.e = 1;
                }
                chnc chncVar6 = chncVar;
                obj2 = it;
                resolvedRecipient = resolvedRecipient2;
                aherVar2 = aherVar;
                obj3 = next;
                chncVar2 = chncVar6;
                r14 = obj5;
                resolvedRecipient.getClass();
                iE = resolvedRecipient.k().e(r14.h());
                if (iE != 4 || iE == 2) {
                    antr antrVarK = resolvedRecipient.k();
                    SelfIdentityId selfIdentityIdH = r14.h();
                    obj4 = aherVar2.j.get(resolvedRecipient.F());
                    if (obj4 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    this.f = r14;
                    this.g = aherVar2;
                    this.a = chncVar2;
                    this.b = obj2;
                    this.c = obj3;
                    this.d = null;
                    this.e = 2;
                    Object objD = antrVarK.d(selfIdentityIdH, chncVar2, (anyy) obj4);
                    if (objD != fcylVar) {
                        aher aherVar5 = aherVar2;
                        obj9 = r14;
                        obj = objD;
                        obj7 = obj3;
                        obj8 = obj2;
                        chncVar4 = chncVar2;
                        aherVar3 = aherVar5;
                        if (obj != antw.b) {
                        }
                        if (!z) {
                            return obj3;
                        }
                    }
                    return fcylVar;
                }
                z = false;
                aher aherVar6 = aherVar2;
                chncVar3 = chncVar2;
                aherVar3 = aherVar6;
                if (!z) {
                }
            }
        } else {
            ?? r1 = this.d;
            obj3 = this.c;
            obj2 = this.b;
            ?? r6 = this.a;
            aherVar2 = (aher) this.g;
            Object obj10 = this.f;
            fctl.b(obj);
            r14 = obj10;
            resolvedRecipient = r1;
            chncVar2 = r6;
            resolvedRecipient.getClass();
            iE = resolvedRecipient.k().e(r14.h());
            if (iE != 4) {
            }
            antr antrVarK2 = resolvedRecipient.k();
            SelfIdentityId selfIdentityIdH2 = r14.h();
            obj4 = aherVar2.j.get(resolvedRecipient.F());
            if (obj4 != null) {
            }
        }
    }
}
