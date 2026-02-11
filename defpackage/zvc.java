package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import j$.util.Optional;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zvc {
    public final Context a;
    public final fdjx b;
    public final fcsu c;
    public final zvl d;
    public final lwn e;
    public final dnvi f;
    public final dnwx g;
    public final dnuy h;
    public final fdpl i;
    public final abvd j;
    private final zvn k;
    private final ConversationId l;
    private final fdpl m;
    private final arqu n;
    private final fdpl o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zvc(Context context, fdjx fdjxVar, fcsu fcsuVar, zvl zvlVar, zvn zvnVar, lwn lwnVar, ConversationId conversationId, fdpl fdplVar, arqu arquVar, Optional optional, Optional optional2, Optional optional3, Optional optional4) {
        fdpl fdpuVar;
        context.getClass();
        fdjxVar.getClass();
        zvnVar.getClass();
        conversationId.getClass();
        fdplVar.getClass();
        optional.getClass();
        optional2.getClass();
        optional3.getClass();
        this.a = context;
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = zvlVar;
        this.k = zvnVar;
        this.e = lwnVar;
        this.l = conversationId;
        this.m = fdplVar;
        this.n = arquVar;
        dnvi dnviVar = (dnvi) fdct.b(optional);
        this.f = dnviVar;
        this.j = (abvd) fdct.b(optional2);
        this.g = (dnwx) fdct.b(optional3);
        dnuy dnuyVar = (dnuy) fdct.b(optional4);
        this.h = dnuyVar;
        fdui fduiVar = new fdui(new zuw(this, null));
        this.o = fduiVar;
        if (!crbf.e() || dnviVar == null || dnuyVar == null) {
            fdpuVar = new fdpu(null);
        } else {
            fctc fctcVarA = fctd.a(new fdae() { // from class: zur
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    zvc zvcVar = this.a;
                    return fdtg.a(zvcVar.f.e(), zvcVar.b, fdur.b, 1);
                }
            });
            if (!arquVar.a()) {
                fdua fduaVar = new fdua(fduiVar, fdplVar, new zuy(null));
                zvb zvbVar = new zvb(null, fctcVarA);
                int i = fdsn.a;
                fdpuVar = new fdwg(zvbVar, fduaVar);
            } else if (conversationId instanceof PenpalBotConversationId) {
                fdpuVar = new fdpu(null);
            } else {
                zva zvaVar = new zva(null, fctcVarA);
                int i2 = fdsn.a;
                fdpuVar = new fdwg(zvaVar, fduiVar);
            }
        }
        this.i = fdpuVar;
        if (crbf.e() && dnviVar != null && fdbq.f(lwnVar.b("has_pending_emotify_result"), true)) {
            auvw.k(fdjxVar, null, null, new zuu(this, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fduj c(fctc fctcVar) {
        return (fduj) fctcVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        zuv zuvVar;
        if (fcxyVar instanceof zuv) {
            zuvVar = (zuv) fcxyVar;
            int i = zuvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zuvVar.c = i - Integer.MIN_VALUE;
            } else {
                zuvVar = new zuv(this, fcxyVar);
            }
        }
        Object objA = zuvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zuvVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objA);
            dnuy dnuyVar = this.h;
            if (dnuyVar != null) {
                zuvVar.c = 1;
                objA = dnuyVar.a(zuvVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objA);
        if (((Boolean) objA).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(adh adhVar, MessageId messageId, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        zux zuxVar;
        dnvg dnvgVar;
        Uri uri;
        Object obj;
        dnvg dnvgVar2;
        Object obj2;
        if (fcxyVar instanceof zux) {
            zuxVar = (zux) fcxyVar;
            int i = zuxVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                zuxVar.f = i - Integer.MIN_VALUE;
            } else {
                zuxVar = new zux(this, fcxyVar);
            }
        }
        Object objB = zuxVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = zuxVar.f;
        if (i2 == 0) {
            fctl.b(objB);
            Intent intent = adhVar.b;
            dnvgVar = null;
            if (intent == null) {
                uri = null;
                if (uri == null) {
                    dnvi dnviVar = this.f;
                    obj = uri;
                    if (dnviVar != null) {
                        zuxVar.a = messageId;
                        zuxVar.b = fdaeVar;
                        zuxVar.c = uri;
                        zuxVar.f = 1;
                        objB = dnviVar.b(uri, zuxVar);
                        obj2 = uri;
                        if (objB == fcylVar) {
                            return fcylVar;
                        }
                    }
                    dnvgVar2 = dnvgVar;
                    MessageId messageId2 = messageId;
                    if (dnvgVar2 != null) {
                        Objects.toString(obj);
                        throw new IllegalStateException("Can't create sticker from ".concat(String.valueOf(obj)));
                    }
                    this.k.a(anhp.b(dnvgVar2), messageId2, ckmn.EMOTIFY_CREATION, ckmc.ADD_REACTION, null);
                    abvd abvdVar = this.j;
                    if (abvdVar != null) {
                        abvdVar.d(dnww.c);
                    }
                    fdaeVar.invoke();
                } else {
                    abvd abvdVar2 = this.j;
                    if (abvdVar2 != null) {
                        abvdVar2.d(dnww.a);
                    }
                }
            } else {
                if (adhVar.a != -1) {
                    intent = null;
                }
                if (intent != null) {
                    uri = (Uri) intent.getParcelableExtra("resultKey");
                }
                if (uri == null) {
                }
            }
            dnwx dnwxVar = this.g;
            if (dnwxVar != null) {
                dnwxVar.a();
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj3 = zuxVar.c;
        Object obj4 = zuxVar.b;
        Object obj5 = zuxVar.a;
        fctl.b(objB);
        fdaeVar = obj4;
        messageId = obj5;
        obj2 = obj3;
        dnvgVar = (dnvg) objB;
        obj = obj2;
        dnvgVar2 = dnvgVar;
        MessageId messageId22 = messageId;
        if (dnvgVar2 != null) {
        }
    }
}
