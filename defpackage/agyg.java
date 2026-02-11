package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agyg implements bayk {
    public final Context a;
    private final Optional b;
    private final fcsu c;
    private final String d;
    private final fctc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agyg(Optional optional, Context context, fcsu fcsuVar) {
        optional.getClass();
        context.getClass();
        fcsuVar.getClass();
        this.b = optional;
        this.a = context;
        this.c = fcsuVar;
        this.d = optional.isPresent() ? ((cgsa) optional.get()).r() : null;
        this.e = fctd.a(new fdae() { // from class: agyd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                String languageTag = craf.c(this.a.a).toLanguageTag();
                languageTag.getClass();
                return languageTag;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final Object b(MessageCoreData messageCoreData, List list, fcxy fcxyVar) {
        if (!j() || !messageCoreData.cX()) {
            return messageCoreData;
        }
        ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) fcva.Y(list);
        return fdbq.f(bindData != null ? bindData.V() : null, this.d) ? d(messageCoreData, fcxyVar) : messageCoreData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        agye agyeVar;
        MessageCoreData messageCoreData2;
        if (fcxyVar instanceof agye) {
            agyeVar = (agye) fcxyVar;
            int i = agyeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agyeVar.d = i - Integer.MIN_VALUE;
            } else {
                agyeVar = new agye(this, fcxyVar);
            }
        }
        Object objD = agyeVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = agyeVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            cgte cgteVar = (cgte) this.c.b();
            agyeVar.a = messageCoreData;
            agyeVar.d = 1;
            objD = cgteVar.d(agyeVar);
            messageCoreData2 = messageCoreData;
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = agyeVar.a;
            fctl.b(objD);
            messageCoreData2 = obj;
        }
        String str = (String) objD;
        if (str == null) {
            return fctx.a;
        }
        civc civcVarB = civc.b(messageCoreData2.ac());
        civcVarB.e(civa.RCS_PENPAL_NAMESPACE, "PENPAL-CONVERSATION-ID", str);
        messageCoreData2.bs(civcVarB.c());
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        agyf agyfVar;
        if (fcxyVar instanceof agyf) {
            agyfVar = (agyf) fcxyVar;
            int i = agyfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agyfVar.d = i - Integer.MIN_VALUE;
            } else {
                agyfVar = new agyf(this, fcxyVar);
            }
        }
        Object obj = agyfVar.b;
        Object obj2 = fcyl.a;
        int i2 = agyfVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = agyfVar.a;
            fctl.b(obj);
            return obj3;
        }
        fctl.b(obj);
        messageCoreData.dp();
        civc civcVarB = civc.b(messageCoreData.ac());
        civcVarB.e(civa.RCS_PENPAL_NAMESPACE, "LOCALE", (String) this.e.a());
        messageCoreData.bs(civcVarB.c());
        agyfVar.a = messageCoreData;
        agyfVar.d = 1;
        return c(messageCoreData, agyfVar) == obj2 ? obj2 : messageCoreData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final /* synthetic */ void f(MessageCoreData messageCoreData, MessageIdType messageIdType) {
        bayj.a(messageCoreData, messageIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final boolean j() {
        return ((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && this.d != null;
    }

    @Override // defpackage.bayk
    public final /* synthetic */ void h(MessageCoreData messageCoreData) {
    }

    @Override // defpackage.bayk
    public final /* synthetic */ void i(MessageCoreData messageCoreData) {
    }

    @Override // defpackage.bayk
    public final /* synthetic */ Object a(MessageCoreData messageCoreData, fcxy fcxyVar) {
        return messageCoreData;
    }
}
