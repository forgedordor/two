package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctlp implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ oxm b;
    final /* synthetic */ djqn c;
    final /* synthetic */ List d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctlp(fdpm fdpmVar, oxm oxmVar, djqn djqnVar, List list) {
        this.a = fdpmVar;
        this.b = oxmVar;
        this.c = djqnVar;
        this.d = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce A[EDGE_INSN: B:50:0x00ce->B:51:0x00cf BREAK  A[LOOP:2: B:46:0x00b4->B:64:?]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctlo ctloVar;
        Boolean boolValueOf;
        if (fcxyVar instanceof ctlo) {
            ctloVar = (ctlo) fcxyVar;
            int i = ctloVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctloVar.b = i - Integer.MIN_VALUE;
            } else {
                ctloVar = new ctlo(this, fcxyVar);
            }
        }
        Object obj2 = ctloVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctloVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = (List) obj;
            boolean z = false;
            if (this.b.a() != 0) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (fdgn.t(((eji) it.next()).d.toString(), "contact_")) {
                            if (!this.c.b.isEmpty()) {
                            }
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
                ctloVar.b = 1;
                if (fdpmVar.fO(boolValueOf, ctloVar) == fcylVar) {
                }
            } else if (!this.c.b.isEmpty()) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (fdgn.t(((eji) it2.next()).d.toString(), "favorite")) {
                            if (this.d.isEmpty()) {
                            }
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
                ctloVar.b = 1;
                if (fdpmVar.fO(boolValueOf, ctloVar) == fcylVar) {
                }
            } else if (this.d.isEmpty()) {
                z = true;
                boolValueOf = Boolean.valueOf(z);
                ctloVar.b = 1;
                if (fdpmVar.fO(boolValueOf, ctloVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (fdgn.t(((eji) it3.next()).d.toString(), "group_chat_")) {
                            z = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
                ctloVar.b = 1;
                if (fdpmVar.fO(boolValueOf, ctloVar) == fcylVar) {
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
