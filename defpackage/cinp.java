package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cinp extends fcyz implements fdap {
    Object a;
    Object b;
    int c;
    int d;
    final /* synthetic */ cinr e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cinp(cinr cinrVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.e = cinrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x008a, code lost:
    
        if (r10 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c3, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
    
        if (r10 != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x008a -> B:18:0x008d). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        Object obj2;
        int i2;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i3 = this.d;
        if (i3 == 0) {
            fctl.b(obj);
            eiju eijuVarK = this.e.c.k();
            eijuVarK.getClass();
            this.d = 1;
            obj = fdxs.c(eijuVarK, this);
        } else if (i3 != 1) {
            i2 = this.c;
            Object obj3 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            Iterator it2 = obj3;
            obj.getClass();
            it = it2;
            if (((Boolean) obj).booleanValue()) {
                i2++;
                it = it2;
                if (i2 < 0) {
                    fcva.l();
                    it = it2;
                }
            }
            if (it.hasNext()) {
                i = i2;
                Integer num = new Integer(i);
                int iIntValue = num.intValue();
                ekrw ekrwVarH = cinr.a.h();
                ekrwVarH.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeBatchWorker$upgradeEligibleMmsGroups$2", "invokeSuspend", 33, "MmsGroupUpgradeBatchWorker.kt")).r("%d groups attempted to upgrade.", iIntValue);
                return num;
            }
            eiju eijuVarF = ((cinr) obj2).c.F((ConversationId) it.next());
            eijuVarF.getClass();
            this.a = obj2;
            this.b = it;
            this.c = i2;
            this.d = 2;
            obj = fdxs.c(eijuVarF, this);
            it2 = it;
        } else {
            fctl.b(obj);
        }
        ekgb ekgbVar = (ekgb) obj;
        ekrw ekrwVarH2 = cinr.a.h();
        ekrwVarH2.X(eksq.a, "BugleGroupManagement");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeBatchWorker$upgradeEligibleMmsGroups$2", "invokeSuspend", 28, "MmsGroupUpgradeBatchWorker.kt")).t("Upgradable candidate groups: %s", ekgbVar);
        ekgbVar.getClass();
        cinr cinrVar = this.e;
        i = 0;
        if (!ekgbVar.isEmpty()) {
            obj2 = cinrVar;
            i2 = 0;
            it = ekgbVar.iterator();
            if (it.hasNext()) {
            }
        }
        Integer num2 = new Integer(i);
        int iIntValue2 = num2.intValue();
        ekrw ekrwVarH3 = cinr.a.h();
        ekrwVarH3.X(eksq.a, "BugleGroupManagement");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/rcs/groups/mmsgroupupgrade/MmsGroupUpgradeBatchWorker$upgradeEligibleMmsGroups$2", "invokeSuspend", 33, "MmsGroupUpgradeBatchWorker.kt")).r("%d groups attempted to upgrade.", iIntValue2);
        return num2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cinp(this.e, (fcxy) obj).b(fctx.a);
    }
}
