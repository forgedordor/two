package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hyl {
    final /* synthetic */ cuz a;
    final /* synthetic */ String b;
    final /* synthetic */ fdae c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hyl(cuz cuzVar, String str, fdae fdaeVar) {
        this.a = cuzVar;
        this.b = str;
        this.c = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        cuz cuzVar = this.a;
        String str = this.b;
        List list = (List) cuzVar.b(str);
        if (list != null) {
            list.remove(this.c);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        cuzVar.e(str, list);
    }
}
