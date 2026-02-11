package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class aobi extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ anty d;
    final /* synthetic */ List e;
    final /* synthetic */ List f;
    final /* synthetic */ aobn g;
    final /* synthetic */ int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aobi(anty antyVar, List list, List list2, int i, aobn aobnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = antyVar;
        this.e = list;
        this.f = list2;
        this.h = i;
        this.g = aobnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aobi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x00d1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0057, code lost:
    
        if (r14 != r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00eb, code lost:
    
        if (r14 == r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0100, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00d1 -> B:46:0x00f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00eb -> B:43:0x00ee). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Collection collection;
        Iterator it;
        boolean z;
        Collection collection2;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            anty antyVar = this.d;
            List list = this.e;
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList.add(new anue(((ParticipantsTable.BindData) it3.next()).R()));
            }
            eiju eijuVarB = antyVar.f(ekfv.a(arrayList)).b();
            this.c = 1;
            obj = fdxs.c(eijuVarB, this);
        } else if (i != 1) {
            Object obj2 = this.b;
            Object obj3 = this.a;
            fctl.b(obj);
            it2 = obj2;
            collection2 = obj3;
            it = it2;
            collection = collection2;
            if (((Boolean) obj).booleanValue()) {
                z = true;
                it2 = it;
                collection2 = collection;
            } else {
                z = false;
                it2 = it2;
                collection2 = collection2;
            }
            if (it2.hasNext()) {
                SelfIdentityId selfIdentityId = (SelfIdentityId) it2.next();
                int i2 = this.h;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : collection2) {
                    int iE = ((ResolvedRecipient) obj4).k().e(selfIdentityId);
                    if (i2 != iE) {
                        int i3 = i2 - 2;
                        if (i3 != 0 && i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 4 && iE == 5) {
                                }
                            } else if (iE != 3) {
                            }
                        }
                        arrayList2.add(obj4);
                    }
                }
                ArrayList arrayList3 = new ArrayList(fcva.p(arrayList2, 10));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((ResolvedRecipient) it4.next()).F());
                }
                if (z) {
                    eiju eijuVarJ = this.d.J(ekfv.a(arrayList3), selfIdentityId, i2, null);
                    eijuVarJ.getClass();
                    this.a = collection2;
                    this.b = it2;
                    this.c = 2;
                    obj = fdxs.c(eijuVarJ, this);
                    it2 = it2;
                    collection2 = collection2;
                }
                z = false;
                it2 = it2;
                collection2 = collection2;
                if (it2.hasNext()) {
                    return Boolean.valueOf(z);
                }
            }
        } else {
            fctl.b(obj);
        }
        Collection collectionValues = ((ekgp) obj).values();
        collectionValues.getClass();
        collection = collectionValues;
        it = this.f.iterator();
        z = true;
        it2 = it;
        collection2 = collection;
        if (it2.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aobi(this.d, this.e, this.f, this.h, this.g, fcxyVar);
    }
}
