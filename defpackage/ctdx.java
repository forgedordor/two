package defpackage;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Optional;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctdx implements ctdp, ctdl {
    public static final cqce a = cqce.g("BugleDataModel", "XmsViaTelephonySender");
    public final Context b;
    public final cmuq c;
    public final cmqj d;
    public final ceae e;
    public final cmos f;
    public final dzqp g;
    public final ctdq h;
    private final eosc i;
    private final eosc j;
    private final eosc k;
    private final ctdk l;
    private final fcsu m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctdx(Context context, eosc eoscVar, eosc eoscVar2, eosc eoscVar3, cmuq cmuqVar, cmqj cmqjVar, ceae ceaeVar, cmos cmosVar, dzqp dzqpVar, ctdq ctdqVar, ctdk ctdkVar, fcsu fcsuVar) {
        this.b = context;
        this.j = eoscVar;
        this.i = eoscVar2;
        this.k = eoscVar3;
        this.c = cmuqVar;
        this.d = cmqjVar;
        this.e = ceaeVar;
        this.f = cmosVar;
        this.g = dzqpVar;
        this.h = ctdqVar;
        this.l = ctdkVar;
        this.m = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static chvf c() {
        return chvf.j(2, 0).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctdl
    public final eiju a(ctdn ctdnVar) {
        Optional optionalEmpty;
        ctdi ctdiVar = (ctdi) ctdnVar;
        final MessageCoreData messageCoreData = ctdiVar.a;
        ejwl.a(messageCoreData.cO());
        ctdk ctdkVar = this.l;
        cqjy cqjyVar = ctdkVar.d;
        final long jT = messageCoreData.t();
        boolean z = cqjyVar.k;
        final int i = ctdiVar.c;
        final Uri uri = ctdiVar.b;
        if (z) {
            cqbd cqbdVarE = ctdk.a.e();
            cqbdVarE.I("emulate MMS send failure for debugging.");
            cqbdVarE.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, uri);
            cqbdVarE.w(jT);
            cqbdVarE.r();
            chve chveVarJ = chvf.j(1, 0);
            ((chue) chveVarJ).c = uri;
            chveVarJ.b(8);
            optionalEmpty = Optional.of(chveVarJ.a());
        } else if (!ctdkVar.b.a(i).p()) {
            cqbd cqbdVarE2 = ctdk.a.e();
            cqbdVarE2.I("MMS is not enabled by carrier.");
            cqbdVarE2.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, uri);
            cqbdVarE2.w(jT);
            cqbdVarE2.r();
            chve chveVarJ2 = chvf.j(3, 0);
            ((chue) chveVarJ2).c = uri;
            chveVarJ2.b(7);
            optionalEmpty = Optional.of(chveVarJ2.a());
        } else if (ctdkVar.c.b()) {
            optionalEmpty = Optional.empty();
        } else {
            cqbd cqbdVarE3 = ctdk.a.e();
            cqbdVarE3.I("Outgoing MMS is not enabled by Knox policy.");
            cqbdVarE3.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, uri);
            cqbdVarE3.w(jT);
            cqbdVarE3.r();
            chve chveVarJ3 = chvf.j(3, 0);
            ((chue) chveVarJ3).c = uri;
            chveVarJ3.b(7);
            optionalEmpty = Optional.of(chveVarJ3.a());
        }
        if (!optionalEmpty.isPresent()) {
            return eijx.g(new Callable() { // from class: ctdr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.a.d(messageCoreData));
                }
            }, this.i).h(new ejvr() { // from class: ctds
                /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE] complete} */
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Incorrect finally slice size: {[INVOKE, CONSTRUCTOR] complete}, expected: {[INVOKE] complete} */
                /* JADX WARN: Finally extract failed */
                /* JADX WARN: Removed duplicated region for block: B:169:0x0361  */
                /* JADX WARN: Removed duplicated region for block: B:172:0x0370 A[Catch: lj -> 0x0402, DONT_GENERATE, TRY_ENTER, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:175:0x0376 A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:180:0x0387 A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:181:0x038a A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:182:0x0391 A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:183:0x0398 A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:184:0x039f A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:185:0x03a5 A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:186:0x03ab A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:187:0x03b1 A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:188:0x03b7 A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:190:0x03cb A[Catch: lj -> 0x0402, TryCatch #2 {lj -> 0x0402, blocks: (B:202:0x03f6, B:203:0x03f9, B:48:0x0123, B:50:0x012c, B:70:0x01b3, B:72:0x01b8, B:73:0x01bb, B:74:0x01bc, B:179:0x0384, B:180:0x0387, B:191:0x03d1, B:192:0x03e2, B:181:0x038a, B:210:0x0408, B:182:0x0391, B:183:0x0398, B:184:0x039f, B:185:0x03a5, B:186:0x03ab, B:187:0x03b1, B:188:0x03b7, B:189:0x03ca, B:190:0x03cb, B:79:0x01d0, B:165:0x0358, B:175:0x0376, B:177:0x037a, B:172:0x0370, B:194:0x03e5, B:195:0x03e8, B:196:0x03e9, B:197:0x03f0, B:206:0x03fe, B:53:0x015a, B:55:0x0160, B:57:0x016b, B:65:0x0180, B:67:0x018d, B:68:0x01a1, B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:233:0x0064, inners: #14, #16 }] */
                /* JADX WARN: Removed duplicated region for block: B:204:0x03fa  */
                /* JADX WARN: Removed duplicated region for block: B:234:0x030b A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:246:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:290:? A[Catch: all -> 0x035e, SYNTHETIC, TryCatch #16 {all -> 0x035e, blocks: (B:81:0x01fc, B:84:0x0204, B:85:0x020b, B:87:0x0211, B:89:0x021d, B:92:0x0229, B:93:0x0230, B:95:0x0239, B:96:0x023c, B:98:0x0243, B:99:0x0246, B:101:0x024d, B:102:0x0250, B:104:0x0257, B:106:0x0261, B:107:0x0264, B:109:0x026b, B:110:0x026e, B:112:0x029a, B:114:0x02a0, B:116:0x02a6, B:118:0x02b3, B:120:0x02bb, B:131:0x02e3, B:159:0x0337, B:161:0x0341, B:134:0x02e8, B:149:0x030b, B:153:0x0313, B:152:0x0310, B:154:0x0314, B:156:0x0320, B:158:0x0327, B:162:0x034c, B:163:0x0353, B:170:0x0363), top: B:246:0x01fc, outer: #2, inners: #3, #9 }] */
                @Override // defpackage.ejvr
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object apply(Object obj) throws Throwable {
                    String str;
                    Cursor cursorC;
                    int i2;
                    lt[] ltVarArr;
                    int i3;
                    Throwable th;
                    InputStream inputStream;
                    InputStream inputStreamOpenInputStream;
                    Object lzVar;
                    int i4;
                    SparseIntArray sparseIntArray;
                    int i5;
                    String str2 = "failed to send message.";
                    if (!((Boolean) obj).booleanValue()) {
                        return ctdx.c();
                    }
                    Uri uri2 = uri;
                    MessageCoreData messageCoreData2 = messageCoreData;
                    ctdx ctdxVar = this.a;
                    Bundle bundle = new Bundle();
                    bundle.putString("message_id", messageCoreData2.C().b());
                    bundle.putParcelable("updated_message_uri", uri2);
                    Context context = ctdxVar.b;
                    try {
                        ceae ceaeVar = ctdxVar.e;
                        aipo aipoVar = ceaeVar.i;
                        ainv ainvVarB = aipoVar.b("Bugle.Telephony.Query.MmsPdu.Latency");
                        ContentResolver contentResolver = ceaeVar.h;
                        Cursor cursorC2 = cdzz.c(contentResolver, uri2, ceae.a, null, null, null);
                        axie.l(cursorC2);
                        ainvVarB.c();
                        lq lqVar = new lq();
                        long id = ContentUris.parseId(uri2);
                        try {
                            if (cursorC2 != null) {
                                try {
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (cursorC2.getCount() == 1 && cursorC2.moveToFirst()) {
                                    SparseIntArray sparseIntArray2 = ceae.d;
                                    int size = sparseIntArray2.size();
                                    while (true) {
                                        int i6 = size - 1;
                                        if (i6 < 0) {
                                            break;
                                        }
                                        int iValueAt = sparseIntArray2.valueAt(i6);
                                        String str3 = str2;
                                        try {
                                            int iKeyAt = sparseIntArray2.keyAt(i6);
                                            String string = cursorC2.getString(iValueAt);
                                            if (string == null || string.length() <= 0) {
                                                size = i6;
                                                sparseIntArray = sparseIntArray2;
                                            } else {
                                                size = i6;
                                                sparseIntArray = sparseIntArray2;
                                                lqVar.g(new lg(cursorC2.getInt(ceae.c.get(iKeyAt)), ceae.f(string)), iKeyAt);
                                            }
                                            sparseIntArray2 = sparseIntArray;
                                            str2 = str3;
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                        th = th3;
                                        cursorC2.close();
                                        throw th;
                                    }
                                    str = str2;
                                    SparseIntArray sparseIntArray3 = ceae.e;
                                    int size2 = sparseIntArray3.size();
                                    while (true) {
                                        size2--;
                                        if (size2 < 0) {
                                            break;
                                        }
                                        int iValueAt2 = sparseIntArray3.valueAt(size2);
                                        int iKeyAt2 = sparseIntArray3.keyAt(size2);
                                        String string2 = cursorC2.getString(iValueAt2);
                                        if (string2 != null) {
                                            lqVar.j(ceae.f(string2), iKeyAt2);
                                        }
                                    }
                                    SparseIntArray sparseIntArray4 = ceae.f;
                                    int size3 = sparseIntArray4.size();
                                    while (true) {
                                        size3--;
                                        if (size3 < 0) {
                                            break;
                                        }
                                        int iValueAt3 = sparseIntArray4.valueAt(size3);
                                        int iKeyAt3 = sparseIntArray4.keyAt(size3);
                                        if (!cursorC2.isNull(iValueAt3)) {
                                            lqVar.i(cursorC2.getInt(iValueAt3), iKeyAt3);
                                        }
                                    }
                                    SparseIntArray sparseIntArray5 = ceae.g;
                                    int size4 = sparseIntArray5.size();
                                    while (true) {
                                        int i7 = size4 - 1;
                                        if (i7 < 0) {
                                            break;
                                        }
                                        int iValueAt4 = sparseIntArray5.valueAt(i7);
                                        int iKeyAt4 = sparseIntArray5.keyAt(i7);
                                        if (cursorC2.isNull(iValueAt4)) {
                                            i4 = i7;
                                        } else {
                                            i4 = i7;
                                            lqVar.h(cursorC2.getLong(iValueAt4), iKeyAt4);
                                        }
                                        size4 = i4;
                                    }
                                    cursorC2.close();
                                    if (id == -1) {
                                        throw new lj("Error! ID of the message: -1.");
                                    }
                                    ainv ainvVarB2 = aipoVar.b("Bugle.Telephony.Query.AddrPdu.Latency");
                                    Cursor cursorC3 = cdzz.c(contentResolver, Uri.parse(a.A(id, "content://mms/", "/addr")), new String[]{"address", "charset", BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE}, null, null, null);
                                    axie.l(cursorC3);
                                    ainvVarB2.c();
                                    if (cursorC3 != null) {
                                        while (cursorC3.moveToNext()) {
                                            try {
                                                String string3 = cursorC3.getString(0);
                                                if (!TextUtils.isEmpty(string3)) {
                                                    int i8 = cursorC3.getInt(2);
                                                    if (i8 != 129 && i8 != 130) {
                                                        if (i8 == 137) {
                                                            lqVar.g(new lg(cursorC3.getInt(1), ceae.f(string3)), i8);
                                                        } else if (i8 != 151) {
                                                            cqca.f("Bugle", a.g(i8, "PduPersister: Unknown address type: "));
                                                        }
                                                    }
                                                    lqVar.f(new lg(cursorC3.getInt(1), ceae.f(string3)), i8);
                                                }
                                            } catch (Throwable th4) {
                                                cursorC3.close();
                                                throw th4;
                                            }
                                        }
                                        cursorC3.close();
                                    }
                                    int iA = lqVar.a(140);
                                    ln lnVar = new ln();
                                    if (iA == 132) {
                                        ainv ainvVarB3 = ceaeVar.i.b("Bugle.Telephony.Query.PartsPdu.Latency");
                                        ContentResolver contentResolver2 = ceaeVar.h;
                                        cursorC = cdzz.c(contentResolver2, Uri.parse(a.A(id, "content://mms/", "/part")), ceae.b, null, null, null);
                                        axie.l(cursorC);
                                        ainvVarB3.c();
                                        if (cursorC == null) {
                                            try {
                                                if (cursorC.getCount() == 0) {
                                                    i2 = iA;
                                                    cqca.i("Bugle", a.A(id, "PduPersister: loadParts(", "): no part to load."));
                                                    ltVarArr = null;
                                                    if (ltVarArr != null) {
                                                        for (lt ltVar : ltVarArr) {
                                                            lnVar.d(ltVar);
                                                        }
                                                    }
                                                    iA = i2;
                                                    switch (iA) {
                                                        case 128:
                                                            lzVar = new lz(lqVar, lnVar);
                                                            break;
                                                        case 129:
                                                        case 137:
                                                        case 138:
                                                        case 139:
                                                        case 140:
                                                        case 141:
                                                        case 142:
                                                        case 143:
                                                        case 144:
                                                        case 145:
                                                        case 146:
                                                        case 147:
                                                        case 148:
                                                        case 149:
                                                        case 150:
                                                        case 151:
                                                            throw new lj("Unsupported PDU type: ".concat(String.valueOf(Integer.toHexString(iA))));
                                                        case 130:
                                                            lzVar = new ll(lqVar);
                                                            break;
                                                        case 131:
                                                            lzVar = new lm(lqVar);
                                                            break;
                                                        case 132:
                                                            lzVar = new lx(lqVar, lnVar);
                                                            break;
                                                        case 133:
                                                            lzVar = new lb(lqVar);
                                                            break;
                                                        case 134:
                                                            lzVar = new lf(lqVar);
                                                            break;
                                                        case 135:
                                                            lzVar = new lw(lqVar);
                                                            break;
                                                        case 136:
                                                            lzVar = new lv(lqVar);
                                                            break;
                                                        default:
                                                            throw new lj("Unrecognized PDU type: ".concat(String.valueOf(Integer.toHexString(iA))));
                                                    }
                                                } else {
                                                    lt[] ltVarArr2 = new lt[cursorC.getCount()];
                                                    int i9 = 0;
                                                    while (cursorC.moveToNext()) {
                                                        lt ltVar2 = new lt();
                                                        Integer numValueOf = !cursorC.isNull(1) ? Integer.valueOf(cursorC.getInt(1)) : null;
                                                        if (numValueOf != null) {
                                                            ltVar2.d(numValueOf.intValue());
                                                        }
                                                        Integer num = numValueOf;
                                                        byte[] bArrE = ceae.e(cursorC, 2);
                                                        if (bArrE != null) {
                                                            ltVar2.e(bArrE);
                                                        }
                                                        byte[] bArrE2 = ceae.e(cursorC, 3);
                                                        if (bArrE2 != null) {
                                                            ltVar2.f(bArrE2);
                                                        }
                                                        byte[] bArrE3 = ceae.e(cursorC, 4);
                                                        if (bArrE3 != null) {
                                                            ltVar2.g(bArrE3);
                                                        }
                                                        byte[] bArrE4 = ceae.e(cursorC, 5);
                                                        if (bArrE4 == null) {
                                                            throw new lj("Content-Type must be set.");
                                                        }
                                                        ltVar2.h(bArrE4);
                                                        byte[] bArrE5 = ceae.e(cursorC, 6);
                                                        if (bArrE5 != null) {
                                                            ltVar2.j(bArrE5);
                                                        }
                                                        byte[] bArrE6 = ceae.e(cursorC, 7);
                                                        if (bArrE6 != null) {
                                                            ltVar2.k(bArrE6);
                                                        }
                                                        int i10 = iA;
                                                        lt[] ltVarArr3 = ltVarArr2;
                                                        Uri uri3 = Uri.parse("content://mms/part/" + cursorC.getLong(0));
                                                        ltVar2.e = uri3;
                                                        String strC = ceae.c(bArrE4);
                                                        if (le.m(strC) || le.f(strC) || le.z(strC)) {
                                                            i3 = i9;
                                                        } else {
                                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                            if ("text/plain".equals(strC) || "application/smil".equals(strC) || "text/html".equals(strC)) {
                                                                i3 = i9;
                                                                byte[] bArrE7 = new lg(num != null ? num.intValue() : 106, ejwk.b(cursorC.getString(8))).e();
                                                                byteArrayOutputStream.write(bArrE7, 0, bArrE7.length);
                                                            } else {
                                                                try {
                                                                    inputStreamOpenInputStream = contentResolver2.openInputStream(uri3);
                                                                } catch (IOException e) {
                                                                    e = e;
                                                                    inputStream = null;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    inputStream = null;
                                                                }
                                                                try {
                                                                    byte[] bArr = new byte[256];
                                                                    int i11 = inputStreamOpenInputStream.read(bArr);
                                                                    while (i11 >= 0) {
                                                                        int i12 = i9;
                                                                        byteArrayOutputStream.write(bArr, 0, i11);
                                                                        i11 = inputStreamOpenInputStream.read(bArr);
                                                                        i9 = i12;
                                                                    }
                                                                    i3 = i9;
                                                                    if (inputStreamOpenInputStream != null) {
                                                                        try {
                                                                            inputStreamOpenInputStream.close();
                                                                        } catch (IOException e2) {
                                                                            cqca.h("Bugle", e2, "PduPersister: Failed to close stream");
                                                                        }
                                                                    }
                                                                } catch (IOException e3) {
                                                                    e = e3;
                                                                    inputStream = inputStreamOpenInputStream;
                                                                    try {
                                                                        cqca.h("Bugle", e, "PduPersister: Failed to load part data");
                                                                        cursorC.close();
                                                                        throw new lj(e);
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        if (inputStream != null) {
                                                                            throw th;
                                                                        }
                                                                        try {
                                                                            inputStream.close();
                                                                            throw th;
                                                                        } catch (IOException e4) {
                                                                            cqca.h("Bugle", e4, "PduPersister: Failed to close stream");
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    inputStream = inputStreamOpenInputStream;
                                                                    if (inputStream != null) {
                                                                    }
                                                                }
                                                            }
                                                            ltVar2.i(byteArrayOutputStream.toByteArray());
                                                        }
                                                        ltVarArr3[i3] = ltVar2;
                                                        i9 = i3 + 1;
                                                        iA = i10;
                                                        ltVarArr2 = ltVarArr3;
                                                    }
                                                    i2 = iA;
                                                    lt[] ltVarArr4 = ltVarArr2;
                                                    cursorC.close();
                                                    ltVarArr = ltVarArr4;
                                                    if (ltVarArr != null) {
                                                    }
                                                    iA = i2;
                                                    switch (iA) {
                                                    }
                                                }
                                            } finally {
                                                if (cursorC != null) {
                                                    cursorC.close();
                                                }
                                            }
                                        } else {
                                            i2 = iA;
                                            cqca.i("Bugle", a.A(id, "PduPersister: loadParts(", "): no part to load."));
                                            ltVarArr = null;
                                            if (ltVarArr != null) {
                                            }
                                            iA = i2;
                                            switch (iA) {
                                            }
                                        }
                                    } else {
                                        if (iA == 128) {
                                            iA = 128;
                                            ainv ainvVarB32 = ceaeVar.i.b("Bugle.Telephony.Query.PartsPdu.Latency");
                                            ContentResolver contentResolver22 = ceaeVar.h;
                                            cursorC = cdzz.c(contentResolver22, Uri.parse(a.A(id, "content://mms/", "/part")), ceae.b, null, null, null);
                                            axie.l(cursorC);
                                            ainvVarB32.c();
                                            if (cursorC == null) {
                                            }
                                        }
                                        switch (iA) {
                                        }
                                    }
                                } else {
                                    str = "failed to send message.";
                                    if (cursorC2 != null) {
                                        cursorC2.close();
                                    }
                                    lzVar = null;
                                }
                            }
                            lz lzVar2 = (lz) lzVar;
                            long j = jT;
                            if (lzVar2 == null) {
                                cqbd cqbdVarE4 = ctdx.a.e();
                                cqbdVarE4.I("Sending MMS was deleted.");
                                cqbdVarE4.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, uri2);
                                cqbdVarE4.w(j);
                                cqbdVarE4.r();
                                chve chveVarJ4 = chvf.j(3, 0);
                                ((chue) chveVarJ4).c = uri2;
                                return chveVarJ4.a();
                            }
                            int i13 = i;
                            cqbd cqbdVarA = ctdx.a.a();
                            cqbdVarA.I("Sending MMS.");
                            cqbdVarA.A("message uri", uri2);
                            cqbdVarA.w(j);
                            cqbdVarA.r();
                            bundle.putInt("sub_id", i13);
                            try {
                                cmos cmosVar = ctdxVar.f;
                                cqbd cqbdVarC = cmos.a.c();
                                cqbdVarC.I("Sending MMS.");
                                cqbdVarC.l(uri2);
                                cqbdVarC.I("type:");
                                cqbdVarC.G(lzVar2.a());
                                cqbdVarC.v(", size:");
                                cqbdVarC.H(lzVar2.a.b(142));
                                cqbdVarC.r();
                                i5 = 0;
                                try {
                                    cmosVar.d(context, i13, uri2, null, lzVar2, true, bundle, j);
                                    ctdxVar.g.e(new dzfh("MMS sent"), null);
                                    return chvf.i;
                                } catch (cmor e5) {
                                    e = e5;
                                    uri2 = uri2;
                                    ctdx.a.o(str, e);
                                    chve chveVarJ5 = chvf.j(e.a, e.b);
                                    ((chue) chveVarJ5).c = uri2;
                                    return chveVarJ5.a();
                                } catch (IllegalArgumentException e6) {
                                    e = e6;
                                    uri2 = uri2;
                                    ctdx.a.o("invalid message to send.", e);
                                    chve chveVarJ6 = chvf.j(2, i5);
                                    ((chue) chveVarJ6).c = uri2;
                                    return chveVarJ6.a();
                                }
                            } catch (cmor e7) {
                                e = e7;
                            } catch (IllegalArgumentException e8) {
                                e = e8;
                                i5 = 0;
                            }
                        } catch (lj e9) {
                            e = e9;
                            str2 = str;
                            ctdx.a.o(str2, e);
                            chve chveVarJ7 = chvf.j(2, 0);
                            ((chue) chveVarJ7).c = uri2;
                            return chveVarJ7.a();
                        }
                    } catch (lj e10) {
                        e = e10;
                    }
                }
            }, this.j).h(new ejvr() { // from class: ctdt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    return ((chvf) obj).l(bvec.TELEPHONY_UNSPECIFIED);
                }
            }, this.k);
        }
        return eiju.g(eork.i(((chvf) optionalEmpty.get()).l(bvec.TELEPHONY_UNSPECIFIED)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctdp
    public final eiju b(final ctdo ctdoVar) {
        final MessageCoreData messageCoreData = ((ctdj) ctdoVar).a;
        ejwl.a(messageCoreData.dg());
        return eijx.g(new Callable() { // from class: ctdu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.a.d(messageCoreData));
            }
        }, this.i).h(new ejvr() { // from class: ctdv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                String strB;
                boolean zBooleanValue;
                if (!((Boolean) obj).booleanValue()) {
                    return ctdx.c();
                }
                MessageCoreData messageCoreData2 = messageCoreData;
                ctdo ctdoVar2 = ctdoVar;
                ctdx ctdxVar = this.a;
                if (!((Boolean) cgwx.a.e()).booleanValue() || messageCoreData2.R() == null) {
                    ctdq ctdqVar = ctdxVar.h;
                    MessagePartCoreData messagePartCoreDataH = messageCoreData2.H();
                    strB = messagePartCoreDataH == null ? (!ctdqVar.b.a() || ejwk.c(messageCoreData2.az())) ? ejwk.b(messageCoreData2.as()) : ejwk.b(messageCoreData2.az()) : messageCoreData2.cq() ? ctdqVar.a.a(messagePartCoreDataH) : messageCoreData2.ap();
                } else {
                    strB = ((Boolean) cgwx.b.e()).booleanValue() ? ejwk.b(messageCoreData2.as()) : messageCoreData2.aE();
                }
                String str = strB;
                ctdj ctdjVar = (ctdj) ctdoVar2;
                alqm alqmVar = ctdjVar.d;
                if (((Boolean) cdak.a.e()).booleanValue()) {
                    Context context = ctdxVar.b;
                    if (crad.c()) {
                        cczv cczvVar = alvx.a;
                        if ("119".equals(alqmVar.k(((Boolean) new ejxr() { // from class: alvo
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejxr
                            public final Object get() {
                                return Boolean.valueOf(eotp.a("bugle.enable_mi_in_national_emergency_util", "bugle"));
                            }
                        }.get()).booleanValue()))) {
                            Intent intent = new Intent("com.lge.mms.action.MMS_119APP_REQUEST");
                            intent.putExtra("startFlag", "003");
                            context.sendBroadcast(intent);
                        }
                    }
                }
                int i = ctdjVar.c;
                cmqj cmqjVar = ctdxVar.d;
                Uri uri = ctdjVar.b;
                String str2 = ctdjVar.e;
                cmuq cmuqVar = ctdxVar.c;
                cmum cmumVar = cmuqVar.d;
                if (cmumVar.a(i).t()) {
                    boolean zS = cmumVar.a(i).s();
                    zBooleanValue = ((Boolean) cmuqVar.b(i).f().orElse(Boolean.valueOf(zS))).booleanValue();
                    ekrw ekrwVarE = cmuq.a.e();
                    ekrwVarE.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/sms/config/MmsSmsPreferenceUtils", "isDeliveryReportRequired", 77, "MmsSmsPreferenceUtils.java")).H("SMS delivery reports pref: %b (default: %b)", zBooleanValue, zS);
                } else {
                    ekrw ekrwVarE2 = cmuq.a.e();
                    ekrwVarE2.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/sms/config/MmsSmsPreferenceUtils", "isDeliveryReportRequired", 69, "MmsSmsPreferenceUtils.java")).q("SMS delivery reports disabled by subscription");
                    zBooleanValue = false;
                }
                return cmqjVar.r(alqmVar, str, uri, i, ejwk.b(str2), zBooleanValue, messageCoreData2.C(), messageCoreData2.t());
            }
        }, this.j).h(new ejvr() { // from class: ctdw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return ((chvf) obj).l(bvec.TELEPHONY_UNSPECIFIED);
            }
        }, this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(MessageCoreData messageCoreData) {
        bvec bvecVar = bvec.TELEPHONY_UNSPECIFIED;
        messageCoreData.ca(bvecVar);
        String[] strArr = MessagesTable.a;
        brdu brduVar = new brdu();
        brduVar.ap("updateXmsTransport");
        brduVar.al();
        brduVar.V(bvecVar);
        brduVar.ap("updateXmsTransport");
        boolean zV = ((baxe) this.m.b()).V(messageCoreData.A(), messageCoreData.C(), brduVar);
        if (!zV) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("Unable to update XmsTransport when trying to send the message via Telephony");
            cqbdVarE.A("messageId", messageCoreData.C());
            cqbdVarE.r();
        }
        return zV;
    }
}
