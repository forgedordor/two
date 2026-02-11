package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyue {
    public final dyax a;
    public String b;
    private final dxxk c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyue(dyax dyaxVar, dxxk dxxkVar) {
        this.a = dyaxVar;
        this.c = dxxkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ekgb ekgbVar) {
        Object obj;
        dyax dyaxVar = this.a;
        dyaxVar.g(ekgbVar);
        if (!ekgbVar.isEmpty() && dyaxVar.a() == null) {
            String str = this.b;
            if (str != null) {
                int i = ((ekoe) ekgbVar).c;
                int i2 = 0;
                while (i2 < i) {
                    obj = ekgbVar.get(i2);
                    i2++;
                    if (str.equals(this.c.b(obj))) {
                        break;
                    }
                }
                obj = null;
                if (obj != null || !ekgbVar.contains(obj)) {
                    obj = ekgbVar.get(0);
                }
                dyaxVar.h(obj);
            } else {
                obj = null;
                if (obj != null) {
                    obj = ekgbVar.get(0);
                    dyaxVar.h(obj);
                }
            }
        }
        if (ekgbVar.isEmpty()) {
            return;
        }
        this.b = null;
    }
}
