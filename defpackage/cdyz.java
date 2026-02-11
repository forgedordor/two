package defpackage;

import android.util.Base64;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdyz implements bayk, bayb {
    private static final eksp b = eksp.c("BugleCaption");
    public final Optional a;
    private final bahv c;
    private final ajvr d;
    private final fctc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdyz(bahv bahvVar, ajvr ajvrVar, Optional optional) {
        bahvVar.getClass();
        ajvrVar.getClass();
        optional.getClass();
        this.c = bahvVar;
        this.d = ajvrVar;
        this.a = optional;
        this.e = fctd.a(new fdae() { // from class: cdyw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Optional optional2 = this.a.a;
                if (true != optional2.isPresent()) {
                    optional2 = null;
                }
                if (optional2 != null) {
                    return ((cgsa) optional2.get()).r();
                }
                return null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bayk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageCoreData messageCoreData, List list, fcxy fcxyVar) throws Throwable {
        cdyx cdyxVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cdyx) {
            cdyxVar = (cdyx) fcxyVar;
            int i = cdyxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdyxVar.c = i - Integer.MIN_VALUE;
            } else {
                cdyxVar = new cdyx(this, fcxyVar);
            }
        }
        Object obj = cdyxVar.a;
        Object obj2 = fcyl.a;
        int i2 = cdyxVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cdyxVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("ImageCaptionTransportListener::onBeforeInsertion");
        try {
            cdyxVar.d = eieuVarH;
            cdyxVar.c = 1;
            Object objC = c(messageCoreData, list, cdyxVar);
            if (objC == obj2) {
                return obj2;
            }
            obj = objC;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v24, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, List list, fcxy fcxyVar) throws Throwable {
        cdyy cdyyVar;
        baxt baxtVarG;
        Object obj;
        Object objA;
        if (fcxyVar instanceof cdyy) {
            cdyyVar = (cdyy) fcxyVar;
            int i = cdyyVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdyyVar.e = i - Integer.MIN_VALUE;
            } else {
                cdyyVar = new cdyy(this, fcxyVar);
            }
        }
        Object obj2 = cdyyVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cdyyVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            if (!messageCoreData.cX() || (baxtVarG = messageCoreData.G()) == null) {
                return messageCoreData;
            }
            ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) fcva.Y(list);
            if (fdbq.f(bindData != null ? bindData.V() : null, (String) this.e.a())) {
                obj = messageCoreData;
                messageCoreData.getClass();
                String str = baxtVarG.a;
                civc civcVarB = civc.b(messageCoreData.ac());
                civa civaVar = civa.IMAGE_CAPTION_NAMESPACE;
                byte[] bytes = str.getBytes(fdfy.a);
                bytes.getClass();
                civcVarB.e(civaVar, "Image-Caption", Base64.encodeToString(bytes, 2));
                messageCoreData.bs(civcVarB.c());
                b.n().q("Successfully serialized image caption.");
                return obj;
            }
            ajvr ajvrVar = this.d;
            anyv anyvVar = anyw.a;
            anpj anpjVar = ((DefaultConversation) ajvrVar.L(new BugleConversationId(messageCoreData.A()), false)).d;
            anpjVar.getClass();
            cdza cdzaVar = cdza.b;
            cdyyVar.a = messageCoreData;
            cdyyVar.b = messageCoreData;
            cdyyVar.f = baxtVarG;
            cdyyVar.e = 1;
            objA = anyvVar.a(anpjVar, 2, cdzaVar, cdyyVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = messageCoreData;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            baxt baxtVar = cdyyVar.f;
            Object obj3 = cdyyVar.b;
            obj = cdyyVar.a;
            fctl.b(obj2);
            baxtVarG = baxtVar;
            messageCoreData = obj3;
            objA = obj2;
        }
        if (!((Boolean) objA).booleanValue()) {
            messageCoreData.bo(null);
            messageCoreData.aM(this.c.i(baxtVarG.a));
            b.n().q("Caption capability check failed.");
            return obj;
        }
        messageCoreData.getClass();
        String str2 = baxtVarG.a;
        civc civcVarB2 = civc.b(messageCoreData.ac());
        civa civaVar2 = civa.IMAGE_CAPTION_NAMESPACE;
        byte[] bytes2 = str2.getBytes(fdfy.a);
        bytes2.getClass();
        civcVarB2.e(civaVar2, "Image-Caption", Base64.encodeToString(bytes2, 2));
        messageCoreData.bs(civcVarB2.c());
        b.n().q("Successfully serialized image caption.");
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final /* synthetic */ void d(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final void e(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
        if (messageCoreData.cX()) {
            String strA = cdyv.a(messageCoreData.ac());
            if (strA != null) {
                messageCoreData.bo(new baxt(strA));
            }
            if (messageCoreData.G() != null) {
                ((eksl) b.h()).q("Successfully deserialized an image caption.");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final /* synthetic */ void f(MessageCoreData messageCoreData, MessageIdType messageIdType) {
        bayj.a(messageCoreData, messageIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final boolean j() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final /* synthetic */ void k(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
    }

    @Override // defpackage.bayb
    public final /* synthetic */ void g(MessageCoreData messageCoreData) {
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
