package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tft implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ tfx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tft(fdpm fdpmVar, tfx tfxVar) {
        this.a = fdpmVar;
        this.b = tfxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        tfs tfsVar;
        Object obj2;
        Object next;
        if (fcxyVar instanceof tfs) {
            tfsVar = (tfs) fcxyVar;
            int i = tfsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                tfsVar.b = i - Integer.MIN_VALUE;
            } else {
                tfsVar = new tfs(this, fcxyVar);
            }
        }
        Object obj3 = tfsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tfsVar.b;
        if (i2 == 0) {
            fctl.b(obj3);
            fdpm fdpmVar = this.a;
            ekgb ekgbVar = (ekgb) obj;
            Iterator<E> it = ekgbVar.iterator();
            while (true) {
                obj2 = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                akcf akcfVar = (akcf) next;
                if (akcfVar.a == aukf.CONVERSATION_CLASSIFICATION_TYPE_SAVE_BIRTHDAY && fdbq.f(akcfVar.d, tep.c(this.b.a).toString())) {
                    break;
                }
            }
            Iterator<E> it2 = ekgbVar.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((akcf) next2).a == aukf.CONVERSATION_CLASSIFICATION_TYPE_BIRTHDAY) {
                    obj2 = next2;
                    break;
                }
            }
            fcti fctiVar = new fcti(next, obj2);
            tfsVar.b = 1;
            if (fdpmVar.fO(fctiVar, tfsVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj3);
        }
        return fctx.a;
    }
}
