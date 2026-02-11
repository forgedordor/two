package com.google.android.apps.messaging.shared.datamodel.action;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessSentMessageAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementResponse;
import com.sun.jna.Function;
import defpackage.aoyd;
import defpackage.aoyf;
import defpackage.aubi;
import defpackage.aubk;
import defpackage.aubl;
import defpackage.augm;
import defpackage.axyl;
import defpackage.axym;
import defpackage.aymo;
import defpackage.aypy;
import defpackage.baro;
import defpackage.bary;
import defpackage.basd;
import defpackage.cmoi;
import defpackage.cmqb;
import defpackage.cqey;
import defpackage.dfea;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.eiju;
import defpackage.ejwl;
import defpackage.ejxr;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.ekrw;
import defpackage.eksq;
import defpackage.elgm;
import defpackage.elpf;
import defpackage.elpg;
import defpackage.enxu;
import defpackage.enyw;
import defpackage.eoth;
import defpackage.evrj;
import defpackage.evwz;
import defpackage.fcsu;
import defpackage.fdae;
import defpackage.febt;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.OptionalInt;
import j$.util.function.Consumer$CC;
import java.io.File;
import java.util.UUID;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ProcessSentMessageAction extends Action<Void> {
    public final axym b;
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction");
    public static final Parcelable.Creator<Action<?>> CREATOR = new axyl();

    /* compiled from: PG */
    public interface a {
        aypy bh();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ProcessSentMessageAction(axym axymVar) {
        super(elgm.PROCESS_SENT_MESSAGE_ACTION);
        this.b = axymVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("ProcessSentMessageAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.ProcessSentMessage.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eiju e() {
        aymo aymoVar = this.v;
        basd basdVarB = basd.b(aymoVar.f(), "rcs_message_id");
        if (basdVarB.k() && aymoVar.b("status", 2) == 0) {
            axym axymVar = this.b;
            axymVar.f.d(basdVarB, bary.a, true);
        }
        axym axymVar2 = this.b;
        fcsu fcsuVar = axymVar2.k;
        ((cmoi) fcsuVar.b()).e(basdVarB, 1);
        return ((cmoi) fcsuVar.b()).a(basdVarB, axymVar2.l, new fdae() { // from class: axyj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return this.a.b();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ljava/lang/Object; */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Void b() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleDataModel");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "executeAction", 641, "ProcessSentMessageAction.java")).q("ProcessSentMessageAction::executeInScope");
        eieu eieuVarK = eiiy.k("ProcessSentMessageAction::executeActionInScope");
        try {
            Void r1 = (Void) this.b.i.b(new ejxr() { // from class: axyk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:105:0x0323  */
                /* JADX WARN: Removed duplicated region for block: B:112:0x035e A[Catch: all -> 0x0555, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:114:0x0385  */
                /* JADX WARN: Removed duplicated region for block: B:115:0x0388  */
                /* JADX WARN: Removed duplicated region for block: B:127:0x03d5  */
                /* JADX WARN: Removed duplicated region for block: B:131:0x03e3 A[Catch: all -> 0x0555, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:137:0x041b A[Catch: all -> 0x0555, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:164:0x0484 A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:191:0x04eb  */
                /* JADX WARN: Removed duplicated region for block: B:195:0x04fb A[ADDED_TO_REGION] */
                /* JADX WARN: Removed duplicated region for block: B:200:0x050b A[Catch: all -> 0x0555, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:201:0x050e A[Catch: all -> 0x0555, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:204:0x051e A[Catch: all -> 0x0555, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:205:0x0527 A[Catch: all -> 0x0555, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:219:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:230:0x039a A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:42:0x0146  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x016e  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x016f  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x0208  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0214 A[Catch: all -> 0x0555, TRY_ENTER, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:94:0x02c8 A[Catch: all -> 0x0555, TryCatch #2 {all -> 0x0555, blocks: (B:5:0x0038, B:7:0x007f, B:8:0x008b, B:11:0x009f, B:40:0x013d, B:45:0x0165, B:56:0x01bf, B:58:0x01de, B:66:0x0214, B:70:0x021e, B:72:0x022d, B:74:0x0233, B:76:0x025f, B:78:0x026b, B:80:0x027c, B:83:0x0287, B:85:0x028b, B:87:0x02a0, B:89:0x02a4, B:94:0x02c8, B:106:0x0335, B:108:0x033b, B:111:0x0342, B:112:0x035e, B:116:0x038a, B:118:0x039a, B:120:0x03a4, B:129:0x03d9, B:131:0x03e3, B:133:0x03ed, B:135:0x040b, B:137:0x041b, B:138:0x041f, B:161:0x0463, B:140:0x0425, B:141:0x0428, B:142:0x042b, B:143:0x042e, B:144:0x0431, B:145:0x0434, B:146:0x0437, B:147:0x043a, B:148:0x043d, B:149:0x0440, B:150:0x0443, B:151:0x0446, B:152:0x0449, B:153:0x044c, B:154:0x044f, B:155:0x0452, B:156:0x0455, B:157:0x0458, B:158:0x045b, B:159:0x045e, B:160:0x0461, B:162:0x0467, B:165:0x0486, B:168:0x049a, B:170:0x04a0, B:171:0x04a6, B:174:0x04b0, B:176:0x04b6, B:177:0x04bc, B:179:0x04c2, B:181:0x04c8, B:183:0x04ce, B:184:0x04d5, B:186:0x04dd, B:188:0x04e3, B:193:0x04f5, B:196:0x04fd, B:198:0x0505, B:200:0x050b, B:201:0x050e, B:202:0x0510, B:204:0x051e, B:206:0x052b, B:205:0x0527, B:189:0x04e6, B:126:0x03b4, B:90:0x02a7, B:91:0x02bd, B:99:0x02e7, B:101:0x030e, B:61:0x01e3, B:49:0x0171, B:51:0x017f, B:52:0x0184, B:54:0x018a, B:55:0x0197, B:44:0x014d, B:13:0x00af, B:15:0x00b5, B:16:0x00c2, B:18:0x00d2, B:20:0x00d8, B:24:0x00fd, B:26:0x0102, B:27:0x0120, B:38:0x0136, B:37:0x0133, B:34:0x012e), top: B:223:0x0038, inners: #0, #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:95:0x02d8  */
                @Override // defpackage.ejxr
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object get() throws Throwable {
                    eieu eieuVar;
                    basd basdVar;
                    MessageCoreData messageCoreDataB;
                    eieu eieuVar2;
                    int iB;
                    MessageCoreData messageCoreData;
                    MessageIdType messageIdType;
                    int iB2;
                    String strL;
                    int i;
                    int i2;
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    ProcessSentMessageAction processSentMessageAction;
                    Uri uri;
                    int i3;
                    int iA;
                    long j;
                    String str5;
                    int i4;
                    enxu enxuVar;
                    enyw enywVar;
                    String str6;
                    elpf elpfVarB;
                    enyw enywVar2;
                    elpf elpfVar;
                    ProcessSentMessageAction processSentMessageAction2;
                    Optional optional;
                    elpf elpfVar2;
                    febt febtVar;
                    long length;
                    ly lyVar;
                    int i5;
                    eieu eieuVarK2 = eiiy.k("ProcessSentMessageAction.executeAction");
                    ProcessSentMessageAction processSentMessageAction3 = this.a;
                    aymo aymoVar = processSentMessageAction3.v;
                    try {
                        MessageIdType messageIdTypeB = bary.b(aymoVar.l("message_id"));
                        basd basdVarB = basd.b(aymoVar.f(), "rcs_message_id");
                        eieuVar = eieuVarK2;
                        try {
                            baro baroVar = new baro(aymoVar.f().getString("datagram_id"));
                            Uri uri2 = (Uri) aymoVar.h("message_uri");
                            Uri uri3 = (Uri) aymoVar.h("updated_message_uri");
                            boolean zY = aymoVar.y("sent_by_mms_api_or_lib");
                            axym axymVar = processSentMessageAction3.b;
                            long jE = aymoVar.e("delivered_time", axymVar.c.f().toEpochMilli());
                            Optional optionalEmpty = Optional.empty();
                            if (aymoVar.x("is_revocation_supported")) {
                                optionalEmpty = Optional.of(Boolean.valueOf(aymoVar.y("is_revocation_supported")));
                            }
                            Optional optional2 = optionalEmpty;
                            if (!messageIdTypeB.c()) {
                                messageCoreDataB = ((baxe) axymVar.g.b()).A(messageIdTypeB);
                            } else {
                                if (!basd.l(basdVarB)) {
                                    if (((aqbh) axymVar.j.b()).a() && baro.l(baroVar)) {
                                        baxe baxeVar = (baxe) axymVar.g.b();
                                        eieu eieuVarK3 = eiiy.k("MessageDatabaseOperations#readSatelliteMessageData");
                                        try {
                                            String[] strArr = MessagesTable.a;
                                            eieuVar2 = eieuVarK3;
                                            try {
                                                brec brecVar = new brec();
                                                brecVar.U(baroVar);
                                                basdVar = basdVarB;
                                                messageCoreDataB = baxeVar.B(new brdv(brecVar));
                                                eieuVar2.close();
                                                if (messageCoreDataB == null) {
                                                    ekrw ekrwVarJ = ProcessSentMessageAction.a.j();
                                                    ekrwVarJ.X(eksq.a, "BugleDataModel");
                                                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "executeActionInternal", 678, "ProcessSentMessageAction.java")).t("Message is null for datagramId: %s, must have been already deleted from DB.", baroVar.b);
                                                    eieuVar.close();
                                                    return null;
                                                }
                                                messageIdTypeB = messageCoreDataB.C();
                                                messageIdTypeB.getClass();
                                            } catch (Throwable th) {
                                                th = th;
                                                Throwable th2 = th;
                                                try {
                                                    eieuVar2.close();
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    th2.addSuppressed(th3);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            eieuVar2 = eieuVarK3;
                                        }
                                    } else {
                                        basdVar = basdVarB;
                                        messageIdTypeB = messageIdTypeB;
                                        messageCoreDataB = null;
                                    }
                                    iB = aymoVar.b("status", 2);
                                    if (messageCoreDataB != null && iB == 0) {
                                        messageCoreData = messageCoreDataB;
                                        messageIdType = messageIdTypeB;
                                        processSentMessageAction3.b.f.d(messageCoreDataB.F(), messageCoreData.C(), messageCoreData.cX());
                                        iB = 0;
                                    } else {
                                        messageCoreData = messageCoreDataB;
                                        messageIdType = messageIdTypeB;
                                    }
                                    iB2 = processSentMessageAction3.v.b("sub_id", -1);
                                    if (iB2 == -1) {
                                        if (messageCoreData != null) {
                                            axym axymVar2 = processSentMessageAction3.b;
                                            axcy axcyVarE = axymVar2.h.e(messageCoreData.v());
                                            if (axcyVarE != null) {
                                                iB2 = axcyVarE.e();
                                            } else {
                                                if (messageCoreData.cX()) {
                                                    ((ains) axymVar2.n.b()).c("Bugle.Dsdr.DefaultSubscription.Count");
                                                }
                                                ekrw ekrwVarH2 = ProcessSentMessageAction.a.h();
                                                ekrwVarH2.X(eksq.a, "BugleDataModel");
                                                ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "getSubId", 898, "ProcessSentMessageAction.java")).q("Using default subscription subId");
                                                iB2 = processSentMessageAction3.b.h.d().e();
                                            }
                                        } else {
                                            ekrw ekrwVarH22 = ProcessSentMessageAction.a.h();
                                            ekrwVarH22.X(eksq.a, "BugleDataModel");
                                            ((ekrd) ((ekrd) ekrwVarH22).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "getSubId", 898, "ProcessSentMessageAction.java")).q("Using default subscription subId");
                                            iB2 = processSentMessageAction3.b.h.d().e();
                                        }
                                        eieuVar.close();
                                        return null;
                                    }
                                    aymoVar.r("sub_id", iB2);
                                    int iB3 = aymoVar.b("raw_status", 0);
                                    Uri uri4 = (Uri) aymoVar.h("content_uri");
                                    strL = aymoVar.l("draft_id");
                                    if (TextUtils.isEmpty(strL)) {
                                        try {
                                            UUID.fromString(strL);
                                            i = iB;
                                            i2 = iB3;
                                        } catch (IllegalArgumentException e) {
                                            i = iB;
                                            ekrw ekrwVarJ2 = ProcessSentMessageAction.a.j();
                                            i2 = iB3;
                                            ekrwVarJ2.X(eksq.a, "BugleDataModel");
                                            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ2).g(e)).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "executeActionInternal", 706, "ProcessSentMessageAction.java")).q("Could not parse draft ID");
                                        }
                                        long length2 = 0;
                                        if (zY) {
                                            str = "is_ims";
                                            str2 = "key_rcs_transport_type";
                                            str3 = "rcs_diagnostics";
                                            str4 = "format";
                                            processSentMessageAction = processSentMessageAction3;
                                            uri = uri4;
                                            i3 = i2;
                                            iA = i;
                                            j = 0;
                                        } else {
                                            uri2.getClass();
                                            cqaz.k(uri4 != null);
                                            axym axymVar3 = processSentMessageAction3.b;
                                            str = "is_ims";
                                            Context context = axymVar3.a;
                                            File fileE = bxlh.e(context, uri4);
                                            if (fileE == null || !fileE.exists()) {
                                                str4 = "format";
                                                processSentMessageAction = processSentMessageAction3;
                                                length = 0;
                                            } else {
                                                length = fileE.length();
                                                fileE.delete();
                                                str4 = "format";
                                                ekrw ekrwVarF = ProcessSentMessageAction.a.f();
                                                processSentMessageAction = processSentMessageAction3;
                                                ekrwVarF.X(eksq.a, "BugleDataModel");
                                                ((ekrd) ((ekrd) ekrwVarF).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "executeActionInternal", 721, "ProcessSentMessageAction.java")).t("Deleted temp file with outgoing MMS pdu. contentUri %s", uri4);
                                            }
                                            int iA2 = aymoVar.a("result_code");
                                            byte[] bArrA = aymoVar.A(GroupManagementResponse.XML_TAG);
                                            if (bArrA != null) {
                                                uri = uri4;
                                                str2 = "key_rcs_transport_type";
                                                str3 = "rcs_diagnostics";
                                                length2 = bArrA.length;
                                            } else {
                                                str2 = "key_rcs_transport_type";
                                                str3 = "rcs_diagnostics";
                                                uri = uri4;
                                            }
                                            boolean zY2 = aymoVar.y("response_important");
                                            if (iA2 != -1) {
                                                int iA3 = aymoVar.a("http_status_code");
                                                ekrw ekrwVarJ3 = ProcessSentMessageAction.a.j();
                                                ekrwVarJ3.X(eksq.a, "BugleDataModel");
                                                ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "executeActionInternal", 744, "ProcessSentMessageAction.java")).u("Platform returned error. resultCode: %d httpStatusCode:%d", iA2, iA3);
                                                iA = axymVar3.b.a(iA2, iA3, iB2);
                                                i3 = (iA2 != 5 || length <= ((long) axymVar3.e.a(iB2).b())) ? i2 : 10000;
                                            } else if (zY2) {
                                                cmos cmosVar = axymVar3.b;
                                                if (bArrA == null) {
                                                    lyVar = null;
                                                    if (lyVar != null) {
                                                        chvf chvfVarAa = axymVar3.d.aa(context, uri2, lyVar);
                                                        i5 = ((chuf) chvfVarAa).a;
                                                        i3 = ((chuf) chvfVarAa).b;
                                                    } else {
                                                        i3 = i2;
                                                        i5 = i;
                                                    }
                                                    iA = i5;
                                                } else {
                                                    lh lhVarA = new ls(bArrA, cmosVar.c.a(iB2).v()).a();
                                                    if (lhVarA == null) {
                                                        cmos.a.n("send invalid response");
                                                    } else if (lhVarA instanceof ly) {
                                                        lyVar = (ly) lhVarA;
                                                        if (lyVar != null) {
                                                        }
                                                        iA = i5;
                                                    } else {
                                                        cqbd cqbdVarB = cmos.a.b();
                                                        cqbdVarB.I("send response not SendConf");
                                                        cqbdVarB.I(lhVarA.getClass());
                                                        cqbdVarB.r();
                                                    }
                                                    lyVar = null;
                                                    if (lyVar != null) {
                                                    }
                                                    iA = i5;
                                                }
                                            } else {
                                                i3 = i2;
                                                iA = i;
                                            }
                                            j = length2;
                                            length2 = length;
                                        }
                                        if (messageIdType.c() || basd.l(basdVar)) {
                                            int iA4 = aymoVar.a("result_code");
                                            int iA5 = aymoVar.a("http_status_code");
                                            int iB4 = aymoVar.b("sms_error_code", -1);
                                            int iA6 = aymoVar.a("sms_part_count");
                                            String strL2 = aymoVar.l("cloud_sync_id");
                                            int iA7 = elow.a(aymoVar.a("mms_api"));
                                            int i6 = iA7 != 0 ? 1 : iA7;
                                            int iA8 = aymoVar.a("mms_last_connection_failure_cause_code");
                                            int i7 = iA;
                                            str5 = str3;
                                            if (aymoVar.x(str5)) {
                                                i4 = iB2;
                                            } else {
                                                try {
                                                    i4 = iB2;
                                                } catch (evtj e2) {
                                                    e = e2;
                                                    i4 = iB2;
                                                }
                                                try {
                                                    enxuVar = (enxu) evsn.parseFrom(enxu.a, aymoVar.A(str5), evrr.a());
                                                } catch (evtj e3) {
                                                    e = e3;
                                                    ekrw ekrwVarJ4 = ProcessSentMessageAction.a.j();
                                                    ekrwVarJ4.X(eksq.a, "BugleDataModel");
                                                    ((ekrd) ((ekrd) ((ekrd) ekrwVarJ4).g(e)).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "executeActionInternal", 779, "ProcessSentMessageAction.java")).q("Unable to log rcs message failure details");
                                                    enxuVar = null;
                                                    enywVar = enyw.RCS_LEGACY;
                                                    str6 = str2;
                                                    if (aymoVar.x(str6)) {
                                                    }
                                                    Duration durationC = aymoVar.C();
                                                    Optional optionalEmpty2 = Optional.empty();
                                                    if (aymoVar.x("xsl_bugle_sending_status")) {
                                                    }
                                                    Optional optional3 = optionalEmpty2;
                                                    elpfVarB = elpf.b(aymoVar.b("xms_transport", elpf.UNSPECIFIED.h));
                                                    elpfVarB.getClass();
                                                    Optional optionalEmpty3 = Optional.empty();
                                                    if (messageIdType.c()) {
                                                    }
                                                    eieuVar.close();
                                                    return null;
                                                }
                                                enywVar = enyw.RCS_LEGACY;
                                                str6 = str2;
                                                if (aymoVar.x(str6)) {
                                                    int iA9 = aymoVar.a(str6);
                                                    enyw enywVarB = enyw.b(iA9);
                                                    if (enywVarB == null) {
                                                        ekrw ekrwVarJ5 = ProcessSentMessageAction.a.j();
                                                        ekrwVarJ5.X(eksq.a, "BugleDataModel");
                                                        ((ekrd) ((ekrd) ekrwVarJ5).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "executeActionInternal", 787, "ProcessSentMessageAction.java")).r("Transport type is unknown. transportTypeInt: %d", iA9);
                                                        enywVar = enyw.UNKNOWN_RCS_TYPE;
                                                    } else {
                                                        enywVar = enywVarB;
                                                    }
                                                }
                                                Duration durationC2 = aymoVar.C();
                                                Optional optionalEmpty22 = Optional.empty();
                                                if (aymoVar.x("xsl_bugle_sending_status")) {
                                                    switch (aymoVar.a("xsl_bugle_sending_status")) {
                                                        case 0:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_UNSPECIFIED;
                                                            break;
                                                        case 1:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_CHATAPI;
                                                            break;
                                                        case 2:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_SMS;
                                                            break;
                                                        case 3:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_MMS;
                                                            break;
                                                        case 4:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_RCS;
                                                            break;
                                                        case 5:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_CHATAPI;
                                                            break;
                                                        case 6:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_FAST_FAILURE;
                                                            break;
                                                        case 7:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_DISPLAYED;
                                                            break;
                                                        case 8:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_DELIVERED;
                                                            break;
                                                        case 9:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_DELIVERY_EVENT_UNHANDLED;
                                                            break;
                                                        case 10:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_VERIFYING_MESSAGE;
                                                            break;
                                                        case 11:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_NOT_SENT;
                                                            break;
                                                        case 12:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_INSERTING_MESSAGE_FOR_SEND;
                                                            break;
                                                        case 13:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_FILE_TRANSFER;
                                                            break;
                                                        case 14:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_RCS_FILE_TRANSFER;
                                                            break;
                                                        case 15:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_RCS_ENGINE;
                                                            break;
                                                        case 16:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_TELEPHONY_MANAGER_SMS;
                                                            break;
                                                        case 17:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_MMS_SENDER;
                                                            break;
                                                        case 18:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_PASSING_TO_CLOUD_SYNC_SENDER;
                                                            break;
                                                        case 19:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_SLMAPI;
                                                            break;
                                                        case 20:
                                                            febtVar = febt.BUGLE_SENDING_INTERNAL_STATUS_NOT_SENT_MISSING_SUB_ID;
                                                            break;
                                                        default:
                                                            febtVar = null;
                                                            break;
                                                    }
                                                    optionalEmpty22 = Optional.ofNullable(febtVar);
                                                }
                                                Optional optional32 = optionalEmpty22;
                                                elpfVarB = elpf.b(aymoVar.b("xms_transport", elpf.UNSPECIFIED.h));
                                                elpfVarB.getClass();
                                                Optional optionalEmpty32 = Optional.empty();
                                                if (!messageIdType.c() || zY) {
                                                    enywVar2 = enywVar;
                                                    elpfVar = elpfVarB;
                                                    processSentMessageAction2 = processSentMessageAction;
                                                } else {
                                                    processSentMessageAction2 = processSentMessageAction;
                                                    String str7 = str4;
                                                    String strL3 = processSentMessageAction2.v.l(str7);
                                                    enywVar2 = enywVar;
                                                    if (aymoVar.x(str7) && ejuf.e(strL3, "3gpp")) {
                                                        optionalEmpty32 = Optional.of(elol.FORMAT_3GPP_GSM);
                                                    }
                                                    elpfVar = elpfVarB;
                                                    if (aymoVar.x(str7) && ejuf.e(strL3, "3gpp2")) {
                                                        optionalEmpty32 = Optional.of(elol.FORMAT_3GPP2_CDMA);
                                                    }
                                                    if (aymoVar.x(str7) && !ejuf.e(strL3, "3gpp") && !ejuf.e(strL3, "3gpp2")) {
                                                        optionalEmpty32 = Optional.of(elol.UNKNOWN_FORMAT_TYPE);
                                                    }
                                                    String str8 = str;
                                                    if (aymoVar.x(str8)) {
                                                        elpfVar2 = aymoVar.y(str8) ? elpf.TELEPHONY_IMS : elpf.TELEPHONY_UNSPECIFIED;
                                                        optional = optionalEmpty32;
                                                    }
                                                    if (!messageIdType.c() && zY && aymoVar.x("handled_by_carrier_app")) {
                                                        elpfVar2 = !aymoVar.y("handled_by_carrier_app") ? elpf.TELEPHONY_CARRIER_APP : elpf.TELEPHONY_UNSPECIFIED;
                                                    }
                                                    elpf elpfVar3 = elpfVar2;
                                                    ayih ayihVar = processSentMessageAction2.b.f;
                                                    OptionalInt optionalIntOf = aymoVar.x("rcs_chat_session_event_info") ? OptionalInt.of(aymoVar.a("rcs_chat_session_event_info")) : OptionalInt.empty();
                                                    ayihVar.e(messageIdType, basdVar, -1L, uri, uri3, i7, i3, processSentMessageAction2, i4, iA4, iA5, jE, length2, j, iB4, iA6, strL2, enxuVar, i6, optional2, optionalIntOf, enywVar2, iA8, durationC2, optional32, optional, elpfVar3);
                                                }
                                                optional = optionalEmpty32;
                                                elpfVar2 = elpfVar;
                                                if (!messageIdType.c()) {
                                                    if (!aymoVar.y("handled_by_carrier_app")) {
                                                    }
                                                }
                                                elpf elpfVar32 = elpfVar2;
                                                ayih ayihVar2 = processSentMessageAction2.b.f;
                                                if (aymoVar.x("rcs_chat_session_event_info")) {
                                                }
                                                ayihVar2.e(messageIdType, basdVar, -1L, uri, uri3, i7, i3, processSentMessageAction2, i4, iA4, iA5, jE, length2, j, iB4, iA6, strL2, enxuVar, i6, optional2, optionalIntOf, enywVar2, iA8, durationC2, optional32, optional, elpfVar32);
                                            }
                                            enxuVar = null;
                                            enywVar = enyw.RCS_LEGACY;
                                            str6 = str2;
                                            if (aymoVar.x(str6)) {
                                            }
                                            Duration durationC22 = aymoVar.C();
                                            Optional optionalEmpty222 = Optional.empty();
                                            if (aymoVar.x("xsl_bugle_sending_status")) {
                                            }
                                            Optional optional322 = optionalEmpty222;
                                            elpfVarB = elpf.b(aymoVar.b("xms_transport", elpf.UNSPECIFIED.h));
                                            elpfVarB.getClass();
                                            Optional optionalEmpty322 = Optional.empty();
                                            if (messageIdType.c()) {
                                                enywVar2 = enywVar;
                                                elpfVar = elpfVarB;
                                                processSentMessageAction2 = processSentMessageAction;
                                                optional = optionalEmpty322;
                                                elpfVar2 = elpfVar;
                                                if (!messageIdType.c()) {
                                                }
                                                elpf elpfVar322 = elpfVar2;
                                                ayih ayihVar22 = processSentMessageAction2.b.f;
                                                if (aymoVar.x("rcs_chat_session_event_info")) {
                                                }
                                                ayihVar22.e(messageIdType, basdVar, -1L, uri, uri3, i7, i3, processSentMessageAction2, i4, iA4, iA5, jE, length2, j, iB4, iA6, strL2, enxuVar, i6, optional2, optionalIntOf, enywVar2, iA8, durationC22, optional322, optional, elpfVar322);
                                            }
                                        } else {
                                            ekrw ekrwVarF2 = ProcessSentMessageAction.a.f();
                                            ekrwVarF2.X(eksq.a, "BugleDataModel");
                                            ((ekrd) ((ekrd) ekrwVarF2).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessSentMessageAction", "executeActionInternal", 872, "ProcessSentMessageAction.java")).q("No sent message. It was probably a notify response for an MMS download");
                                        }
                                    } else {
                                        i = iB;
                                        i2 = iB3;
                                        long length22 = 0;
                                        if (zY) {
                                        }
                                        if (messageIdType.c()) {
                                            int iA42 = aymoVar.a("result_code");
                                            int iA52 = aymoVar.a("http_status_code");
                                            int iB42 = aymoVar.b("sms_error_code", -1);
                                            int iA62 = aymoVar.a("sms_part_count");
                                            String strL22 = aymoVar.l("cloud_sync_id");
                                            int iA72 = elow.a(aymoVar.a("mms_api"));
                                            if (iA72 != 0) {
                                            }
                                            int iA82 = aymoVar.a("mms_last_connection_failure_cause_code");
                                            int i72 = iA;
                                            str5 = str3;
                                            if (aymoVar.x(str5)) {
                                            }
                                            enxuVar = null;
                                            enywVar = enyw.RCS_LEGACY;
                                            str6 = str2;
                                            if (aymoVar.x(str6)) {
                                            }
                                            Duration durationC222 = aymoVar.C();
                                            Optional optionalEmpty2222 = Optional.empty();
                                            if (aymoVar.x("xsl_bugle_sending_status")) {
                                            }
                                            Optional optional3222 = optionalEmpty2222;
                                            elpfVarB = elpf.b(aymoVar.b("xms_transport", elpf.UNSPECIFIED.h));
                                            elpfVarB.getClass();
                                            Optional optionalEmpty3222 = Optional.empty();
                                            if (messageIdType.c()) {
                                            }
                                        }
                                    }
                                    eieuVar.close();
                                    return null;
                                }
                                messageCoreDataB = ((baxe) axymVar.g.b()).y(basdVarB);
                            }
                            basdVar = basdVarB;
                            iB = aymoVar.b("status", 2);
                            if (messageCoreDataB != null) {
                                messageCoreData = messageCoreDataB;
                                messageIdType = messageIdTypeB;
                                processSentMessageAction3.b.f.d(messageCoreDataB.F(), messageCoreData.C(), messageCoreData.cX());
                                iB = 0;
                                iB2 = processSentMessageAction3.v.b("sub_id", -1);
                                if (iB2 == -1) {
                                }
                                aymoVar.r("sub_id", iB2);
                                int iB32 = aymoVar.b("raw_status", 0);
                                Uri uri42 = (Uri) aymoVar.h("content_uri");
                                strL = aymoVar.l("draft_id");
                                if (TextUtils.isEmpty(strL)) {
                                }
                            }
                            eieuVar.close();
                            return null;
                        } catch (Throwable th5) {
                            th = th5;
                            Throwable th6 = th;
                            try {
                                eieuVar.close();
                                throw th6;
                            } catch (Throwable th7) {
                                th6.addSuppressed(th7);
                                throw th6;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        eieuVar = eieuVarK2;
                    }
                }
            });
            eieuVarK.close();
            return r1;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ProcessSentMessageAction(axym axymVar, int i, Uri uri, Bundle bundle) {
        this(axymVar);
        aymo aymoVar = this.v;
        aymoVar.p("sent_by_mms_api_or_lib", true);
        aymoVar.v("message_id", bundle.getString("message_id"));
        aymoVar.t("message_uri", uri);
        aymoVar.t("updated_message_uri", bundle.getParcelable("updated_message_uri"));
        aymoVar.r("sub_id", bundle.getInt("sub_id", -1));
        aymoVar.r("result_code", i);
        if (axymVar.m.a() && i == 13) {
            aymoVar.r("raw_status", 10006);
        }
        aymoVar.r("http_status_code", bundle.getInt("android.telephony.extra.MMS_HTTP_STATUS", 0));
        aymoVar.t("content_uri", bundle.getParcelable("content_uri"));
        byte[] byteArray = bundle.getByteArray("android.telephony.extra.MMS_DATA");
        if (byteArray != null) {
            aymoVar.q(GroupManagementResponse.XML_TAG, byteArray);
        }
        aymoVar.p("response_important", bundle.getBoolean("response_important"));
        this.v.r("mms_api", 1);
        aymoVar.r("mms_last_connection_failure_cause_code", bundle.getInt("android.telephony.extra.LAST_CONNECTION_FAILURE_CAUSE_CODE"));
        if (bundle.getBoolean("android.telephony.extra.HANDLED_BY_CARRIER_APP")) {
            this.v.r("mms_api", 3);
        }
        aymoVar.r("key_rcs_transport_type", enyw.NOT_RCS.h);
        aymoVar.r("xsl_bugle_sending_status", febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_MMS.a());
        if (bundle.containsKey("android.telephony.extra.HANDLED_BY_CARRIER_APP")) {
            aymoVar.p("handled_by_carrier_app", bundle.getBoolean("android.telephony.extra.HANDLED_BY_CARRIER_APP"));
        }
        aymoVar.r("xms_transport", elpf.TELEPHONY_UNSPECIFIED.h);
    }

    public ProcessSentMessageAction(axym axymVar, Parcel parcel) {
        super(parcel, elgm.PROCESS_SENT_MESSAGE_ACTION);
        this.b = axymVar;
    }

    public ProcessSentMessageAction(axym axymVar, baro baroVar, int i, int i2) {
        this(axymVar);
        ejwl.b(!baroVar.f().isEmpty(), "Missing Datagram Id");
        aymo aymoVar = this.v;
        aymoVar.p("sent_by_mms_api_or_lib", false);
        baro.h(aymoVar.f(), "datagram_id", baroVar);
        aymoVar.r("status", i);
        aymoVar.r("raw_status", 0);
        aymoVar.r("result_code", i2);
        aymoVar.r("key_rcs_transport_type", enyw.NOT_RCS.h);
    }

    public ProcessSentMessageAction(axym axymVar, MessageIdType messageIdType, basd basdVar, Uri uri, Uri uri2, int i, int i2, int i3, int i4, enxu enxuVar, elpf elpfVar) {
        this(axymVar);
        aymo aymoVar = this.v;
        aymoVar.p("sent_by_mms_api_or_lib", false);
        aymoVar.v("message_id", messageIdType.b());
        if (basdVar != null) {
            basd.h(aymoVar.f(), "rcs_message_id", basdVar);
        }
        aymoVar.t("message_uri", uri);
        aymoVar.t("updated_message_uri", uri2);
        aymoVar.r("sub_id", i);
        aymoVar.r("status", i2);
        aymoVar.r("raw_status", i3);
        aymoVar.r("result_code", i4);
        aymoVar.r("sms_error_code", -1);
        aymoVar.r("sms_part_count", 1);
        if (enxuVar != null) {
            aymoVar.q("rcs_diagnostics", enxuVar.toByteArray());
        }
        aymoVar.r("xsl_bugle_sending_status", febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_FAST_FAILURE.a());
        aymoVar.r("xms_transport", elpfVar.h);
    }

    public ProcessSentMessageAction(axym axymVar, MessageIdType messageIdType, String str, int i, int i2) {
        this(axymVar);
        aymo aymoVar = this.v;
        aymoVar.p("sent_by_mms_api_or_lib", false);
        aymoVar.v("message_id", messageIdType.b());
        aymoVar.r("sub_id", i);
        aymoVar.r("status", i2 != -1 ? 2 : 0);
        aymoVar.r("raw_status", 0);
        aymoVar.r("result_code", i2);
        aymoVar.r("sms_error_code", -1);
        aymoVar.r("sms_part_count", 1);
        if (str != null) {
            aymoVar.v("cloud_sync_id", str);
        }
        aymoVar.r("key_rcs_transport_type", enyw.UNKNOWN_RCS_TYPE.h);
    }

    public ProcessSentMessageAction(axym axymVar, basd basdVar, int i, long j, long j2, Duration duration) {
        int i2;
        this(axymVar);
        final aymo aymoVar = this.v;
        aymoVar.p("sent_by_mms_api_or_lib", false);
        basdVar.g(new Consumer() { // from class: axyi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                basd.h(aymoVar.f(), "rcs_message_id", (basd) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        aymoVar.r("http_status_code", 0);
        aymoVar.s("delivered_time", j2);
        aymoVar.r("sms_error_code", -1);
        if (i == 50030) {
            aymoVar.r("status", 0);
            aymoVar.r("raw_status", 0);
            aymoVar.r("result_code", 0);
        } else {
            switch ((int) j) {
                case 59:
                case 60:
                case 62:
                case Function.ALT_CONVENTION /* 63 */:
                    i2 = 3;
                    break;
                case 61:
                default:
                    i2 = 1;
                    break;
            }
            aymoVar.r("status", i2);
            aymoVar.r("result_code", i2);
            aymoVar.r("raw_status", 0);
            aymoVar.r("rcs_chat_session_event_info", dfea.a(j) - 1);
        }
        aymoVar.r("key_rcs_transport_type", enyw.RCS_LEGACY.h);
        aymoVar.G(duration);
        aymoVar.r("xsl_bugle_sending_status", febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_RCS.a());
    }

    public ProcessSentMessageAction(axym axymVar, basd basdVar, aubl aublVar, Instant instant, boolean z, elpg elpgVar, augm augmVar, enxu enxuVar) {
        this(axymVar);
        int i = 1;
        ejwl.b(!basdVar.f().isEmpty(), "Missing RCS Message Id");
        aymo aymoVar = this.v;
        aymoVar.p("sent_by_mms_api_or_lib", false);
        basd.h(aymoVar.f(), "rcs_message_id", basdVar);
        aymoVar.r("http_status_code", 0);
        aymoVar.s("delivered_time", instant.toEpochMilli());
        aymoVar.r("sms_error_code", -1);
        aymoVar.r("raw_status", 0);
        aubk aubkVarB = aubk.b(aublVar.c);
        int iOrdinal = (aubkVarB == null ? aubk.UNKNOWN_STATUS : aubkVarB).ordinal();
        if (iOrdinal == 1) {
            aymoVar.p("is_revocation_supported", z);
            i = 0;
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                aubk aubkVarB2 = aubk.b(aublVar.c);
                throw new IllegalArgumentException(String.format("Unexpected chatApiResult %s for rcsMessageId %s", (aubkVarB2 == null ? aubk.UNKNOWN_STATUS : aubkVarB2).name(), basdVar.b));
            }
            i = !augmVar.c ? 5 : 3;
        }
        aymoVar.r("status", i);
        aubi aubiVarB = aubi.b(aublVar.d);
        aymoVar.r("result_code", (aubiVarB == null ? aubi.UNKNOWN_CAUSE : aubiVarB).v);
        enyw enywVarB = enyw.b(elpgVar.Y);
        aymoVar.r("key_rcs_transport_type", (enywVarB == null ? enyw.UNKNOWN_RCS_TYPE : enywVarB).h);
        if ((augmVar.b & 2) != 0) {
            evrj evrjVar = augmVar.d;
            aymoVar.G(evwz.c(evrjVar == null ? evrj.a : evrjVar));
        }
        if (enxuVar != null) {
            aymoVar.q("rcs_diagnostics", enxuVar.toByteArray());
        }
        aymoVar.r("xsl_bugle_sending_status", febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_CHATAPI.a());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProcessSentMessageAction(axym axymVar, cmqb cmqbVar, MessageIdType messageIdType, Uri uri, int i, int i2, int i3, int i4, String str, Boolean bool) {
        int i5;
        this(axymVar);
        int i6 = i2;
        aymo aymoVar = this.v;
        aymoVar.p("sent_by_mms_api_or_lib", false);
        aymoVar.v("message_id", messageIdType.b());
        aymoVar.t("message_uri", uri);
        aymoVar.r("sub_id", i3);
        if (i == -1) {
            i5 = 0;
        } else {
            i5 = 2;
            if ((!cmqbVar.e.E() && cmqbVar.i.a() > 0) || ((cqey) cmqbVar.f.a()).x()) {
                if (i == 1) {
                    cmqb.a.n("Generic failure");
                } else if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            cmqb.a.r("No service, returning message send status AUTO_RETRY");
                        } else if (i != 5) {
                            int i7 = 41;
                            if (i == 17) {
                                if (((eoth) ((aoyf) cmqbVar.k).a.b()).a("bugle.enable_network_error_network_timeout_retry")) {
                                    if (i6 == 332) {
                                        i5 = 1;
                                        i6 = 332;
                                    } else if (i6 == 41) {
                                        i5 = 1;
                                        i6 = 41;
                                    }
                                }
                                ((ekrd) cmqb.a.k().h("com/google/android/apps/messaging/shared/sms/SmsSender", "getStatusFromResult", 487, "SmsSender.java")).I("Sms ResultCode: %d and ErrCode: %d mapped to RetryAction: %d", Integer.valueOf(i), Integer.valueOf(i6), Integer.valueOf(i5));
                            } else if (i != 112) {
                                cmqb.a.n(defpackage.a.g(i, "Unexpected sent intent resultCode = "));
                            } else if (((eoth) ((aoyd) cmqbVar.l).a.b()).a("bugle.enable_network_error_network_timeout_retry_with_sub_error_code")) {
                                if (i6 == 332) {
                                    i5 = 1;
                                    i7 = 332;
                                } else if (i6 == 41) {
                                    i5 = 1;
                                } else {
                                    i7 = i6;
                                }
                                ((ekrd) cmqb.a.k().h("com/google/android/apps/messaging/shared/sms/SmsSender", "getStatusFromResult", 499, "SmsSender.java")).I("Sms ResultCode: %d and ErrCode: %d mapped to RetryAction: %d", Integer.valueOf(i), Integer.valueOf(i7), Integer.valueOf(i5));
                                i6 = i7;
                            } else {
                                cmqb.a.r("RESULT_RIL_NETWORK_ERR: returning message send status AUTO_RETRY");
                            }
                        } else {
                            cmqb.a.n("Message sending limit is exceeded. Either the telephony is applying throttle, or the user declined the premium SMS feature for Bugle.");
                        }
                        i5 = 1;
                    } else {
                        cmqb.a.n("The PDU sent to the SmsManager was null");
                    }
                } else if (((cqey) cmqbVar.f.a()).x()) {
                    cmqb.a.r("Radio is off, returning message send status AUTO_RETRY");
                    i5 = 1;
                } else {
                    cmqb.a.r("Radio is off");
                }
            }
        }
        aymoVar.r("status", i5);
        aymoVar.r("raw_status", 0);
        aymoVar.r("result_code", i);
        aymoVar.r("sms_error_code", i6);
        aymoVar.r("sms_part_count", i4);
        aymoVar.r("key_rcs_transport_type", enyw.NOT_RCS.h);
        aymoVar.r("xsl_bugle_sending_status", febt.BUGLE_SENDING_INTERNAL_STATUS_RETURNED_FROM_SMS.a());
        if (str != null) {
            aymoVar.v("format", str);
        }
        if (bool != null) {
            aymoVar.p("is_ims", bool.booleanValue());
        }
        aymoVar.r("xms_transport", elpf.TELEPHONY_UNSPECIFIED.h);
    }
}
