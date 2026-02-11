package defpackage;

import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awup implements Comparator {
    final /* synthetic */ awye a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awup(awye awyeVar) {
        this.a = awyeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        awye awyeVar = this.a;
        return fcxl.a(Boolean.valueOf(!awyeVar.a.contains(((awxn) obj).b())), Boolean.valueOf(!awyeVar.a.contains(((awxn) obj2).b())));
    }
}
