package defpackage;

import android.content.Intent;
import android.widget.Toast;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zts extends fcyz implements fdat {
    int a;
    final /* synthetic */ ztv b;
    final /* synthetic */ Intent c;
    final /* synthetic */ String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zts(ztv ztvVar, Intent intent, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ztvVar;
        this.c = intent;
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zts) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007c, code lost:
    
        if (r1.f(r8, r2, r3, r7) == r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            afzc afzcVar = (afzc) this.b.s.b();
            agau agauVar = new agau("CalendarSuggestion", new aeo(), this.c);
            this.a = 1;
            obj = afzcVar.f(agauVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
                ztv ztvVar = this.b;
                crif crifVar = (crif) ztvVar.u.b();
                ConversationIdType conversationIdType = ((BugleConversationId) ztvVar.h.d()).a;
                String str = this.d;
                ezaj ezajVar = ezaj.CONSUMED;
                this.a = 3;
            }
            return fctx.a;
        }
        if (((adh) obj).a == -1) {
            ztv ztvVar2 = this.b;
            Toast.makeText(ztvVar2.g, R.string.calendar_event_added, 0).show();
            String str2 = this.d;
            if (str2 != null) {
                crbi crbiVar = (crbi) ztvVar2.t.b();
                this.a = 2;
                if (crbiVar.f(str2, this) != fcylVar) {
                }
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zts(this.b, this.c, this.d, fcxyVar);
    }
}
