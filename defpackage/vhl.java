package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vhl extends fcyz implements fdat {
    int a;
    final /* synthetic */ vhr b;
    final /* synthetic */ List c;
    final /* synthetic */ fdae d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vhl(vhr vhrVar, List list, fdae fdaeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = vhrVar;
        this.c = list;
        this.d = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((vhl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c5, code lost:
    
        if (r9 != r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d8, code lost:
    
        if (r9 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00da, code lost:
    
        return r0;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            vhr vhrVar = this.b;
            int i2 = vhrVar.k;
            if (i2 == 1) {
                List list = this.c;
                if (list.size() == 1) {
                    ajlt ajltVar = (ajlt) list.get(0);
                    yrn yrnVar = vhrVar.j;
                    long jA = ykm.a(ajltVar);
                    yjo yjoVar = (yjo) yrnVar.a.d.get(ajltVar.b());
                    yit yitVar = yjoVar != null ? yjoVar.b : null;
                    auyl auylVarB = yitVar != null ? yitVar.b() : null;
                    if ((auylVarB != null ? (yis) auylVarB.b() : null) instanceof yki) {
                        Map map = yrnVar.b;
                        Long lValueOf = Long.valueOf(jA);
                        yrm yrmVar = new yrm(new yrj(auylVarB));
                        Object objB = auylVarB.b();
                        objB.getClass();
                        map.put(lValueOf, auyp.b(yrmVar, ((yki) objB).b));
                    }
                    this.a = 1;
                    MessageId messageIdB = ajltVar.b();
                    ekrw ekrwVarH = vhr.a.h();
                    ekrwVarH.X(eksq.a, "Bugle");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(cqnc.c, messageIdB);
                    ajmh ajmhVar = vhrVar.d;
                    ekrdVar.X(cqnc.t, ajmhVar.g());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/actions/deletemessage/DeleteMessageActionPlugin", "deleteRemoteMessage", 342, "DeleteMessageActionPlugin.kt")).q("UI initiated remote message deletion");
                    Object objC = fdxs.c(ajmhVar.C(messageIdB, vhrVar.b.getString(R.string.remote_delete_fallback_text), cqdr.a()), this);
                    if (objC != fcylVar) {
                        objC = fctx.a;
                    }
                }
            } else if (i2 == 2) {
                List list2 = this.c;
                this.a = 2;
                obj = vhrVar.c(list2, this);
            }
        } else if (i == 1) {
            this.d.invoke();
        } else if (((Boolean) obj).booleanValue()) {
            this.d.invoke();
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new vhl(this.b, this.c, this.d, fcxyVar);
    }
}
