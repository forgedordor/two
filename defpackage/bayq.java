package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import java.io.Closeable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bayq extends fcyz implements fdat {
    int a;
    final /* synthetic */ bays b;
    final /* synthetic */ MessageCoreData c;
    final /* synthetic */ List d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bayq(fcxy fcxyVar, bays baysVar, MessageCoreData messageCoreData, List list) {
        super(2, fcxyVar);
        this.b = baysVar;
        this.c = messageCoreData;
        this.d = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bayq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:? */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        if (r8 != r0) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046 A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:17:0x0040, B:19:0x0046, B:24:0x0061, B:16:0x0032), top: B:43:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[Catch: all -> 0x0093, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:17:0x0040, B:19:0x0046, B:24:0x0061, B:16:0x0032), top: B:43:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074 A[Catch: all -> 0x0014, TryCatch #2 {all -> 0x0014, blocks: (B:6:0x000f, B:30:0x0089, B:26:0x006e, B:28:0x0074), top: B:45:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0058 -> B:22:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0087 -> B:30:0x0089). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eieu eieuVarH;
        MessageCoreData messageCoreData;
        Closeable closeable;
        Iterator it;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            eieuVarH = eiiy.h("OutgoingMessageInsertionListenersManager::onBeforeInsertion");
            try {
                bays baysVar = this.b;
                ejxr ejxrVar = bays.a;
                Collection collectionB = baysVar.b();
                messageCoreData = this.c;
                it = collectionB.iterator();
                if (it.hasNext()) {
                }
            } catch (Throwable th) {
                closeable = eieuVarH;
                th = th;
                throw th;
            }
        } else if (i != 1) {
            ?? r1 = this.e;
            closeable = (Closeable) this.f;
            try {
                fctl.b(obj);
                Iterator it3 = r1;
                messageCoreData = (MessageCoreData) obj;
                it2 = it3;
                if (it2.hasNext()) {
                    fczl.a(closeable, null);
                    return messageCoreData;
                }
                bayk baykVar = (bayk) it2.next();
                List list = this.d;
                this.f = closeable;
                this.e = it2;
                this.a = 2;
                obj = baykVar.b(messageCoreData, list, this);
                it3 = it2;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(closeable, th);
                    throw th3;
                }
            }
        } else {
            ?? r12 = this.e;
            ?? r3 = (Closeable) this.f;
            try {
                fctl.b(obj);
                Iterator it4 = r12;
                r3 = r3;
                eieu eieuVar = r3;
                messageCoreData = (MessageCoreData) obj;
                eieuVarH = eieuVar;
                it = it4;
                if (it.hasNext()) {
                    bayk baykVar2 = (bayk) it.next();
                    this.f = eieuVarH;
                    this.e = it;
                    this.a = 1;
                    Object objA = baykVar2.a(messageCoreData, this);
                    if (objA != fcylVar) {
                        r3 = eieuVarH;
                        obj = objA;
                        it4 = it;
                        eieu eieuVar2 = r3;
                        messageCoreData = (MessageCoreData) obj;
                        eieuVarH = eieuVar2;
                        it = it4;
                        if (it.hasNext()) {
                            bays baysVar2 = this.b;
                            ejxr ejxrVar2 = bays.a;
                            closeable = eieuVarH;
                            it2 = baysVar2.b().iterator();
                            if (it2.hasNext()) {
                            }
                        }
                    }
                    return fcylVar;
                }
            } catch (Throwable th4) {
                th = th4;
                closeable = r3;
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bayq bayqVar = new bayq(fcxyVar, this.b, this.c, this.d);
        bayqVar.f = obj;
        return bayqVar;
    }
}
