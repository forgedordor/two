package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chqb extends fcyz implements fdat {
    int a;
    final /* synthetic */ chqg b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chqb(fcxy fcxyVar, chqg chqgVar) {
        super(2, fcxyVar);
        this.b = chqgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chqb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            chqg chqgVar = this.b;
            this.a = 1;
            obj = chqgVar.c.invoke(this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        }
        int iB = 0;
        for (bojh bojhVar : (Iterable) obj) {
            List listK = ((bakt) this.b.b.b()).K(bojhVar.C());
            if (chqa.a(bojhVar)) {
                listK.getClass();
                if (listK.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = listK.iterator();
                    while (it.hasNext()) {
                        if (((ParticipantsTable.BindData) it.next()).G() == chpq.PROFILE_PEOPLE_SHARING_SOURCE) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
            }
            iB += chqa.b(z);
        }
        return new Integer(iB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        chqb chqbVar = new chqb(fcxyVar, this.b);
        chqbVar.c = obj;
        return chqbVar;
    }
}
