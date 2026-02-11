package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzmu implements bzmx {
    public final bmqz a;
    private final bmra b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ bzmu(bmqz bmqzVar, bmra bmraVar) {
        int i;
        switch (bmraVar) {
            case BACKUP_KEY_OBJECT:
            case ENCRYPTION_KEY_OBJECT:
                i = 7;
                break;
            case PARTICIPANT:
                i = 3;
                break;
            case CONVERSATION:
                i = 2;
                break;
            case MESSAGE_OBJECT:
                i = 1;
                break;
            case MESSAGE_PART:
                i = 5;
                break;
            case UNKNOWN_CMS_DATA_TYPE:
                i = -1;
                break;
            default:
                throw new fctg();
        }
        bmqzVar.getClass();
        bmraVar.getClass();
        this.a = bmqzVar;
        this.b = bmraVar;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // defpackage.bzmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(embz embzVar) throws bzmw {
        emcd emcdVar;
        bmra bmraVar = this.b;
        bmqz bmqzVar = this.a;
        switch (bmqzVar) {
            case INITIAL_RESTORE_NON_RETRIABLE:
            case INITIAL_RESTORE_MAX_RETRIED:
                throw new bzmw();
            case BACKUP_CREATE:
            case BACKUP_DELETE:
            case INITIAL_BACKUP_CREATE:
            case INCREMENTAL_BACKUP_CREATE:
                switch (bmraVar) {
                    case BACKUP_KEY_OBJECT:
                    case ENCRYPTION_KEY_OBJECT:
                        emcdVar = emcd.KEY_BACKUP;
                        break;
                    case PARTICIPANT:
                        emcdVar = emcd.PARTICIPANT_BACKUP;
                        break;
                    case CONVERSATION:
                        emcdVar = emcd.CONVERSATION_BACKUP;
                        break;
                    case MESSAGE_OBJECT:
                        emcdVar = emcd.MESSAGE_BACKUP;
                        break;
                    case MESSAGE_PART:
                    case UNKNOWN_CMS_DATA_TYPE:
                        emcdVar = emcd.UNSPECIFIED_BACKUP_TYPE;
                        break;
                    default:
                        throw new fctg();
                }
                embzVar.copyOnWrite();
                emca emcaVar = (emca) embzVar.instance;
                emca emcaVar2 = emca.a;
                emcaVar.c = emcdVar.w;
                int i = 1;
                emcaVar.b |= 1;
                switch (bmqzVar) {
                    case null:
                    case 1:
                        throw new bzmw();
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 11:
                        i = 3;
                        break;
                    case 9:
                        break;
                    case 10:
                        i = 2;
                        break;
                    default:
                        throw new fctg();
                }
                embzVar.copyOnWrite();
                emca emcaVar3 = (emca) embzVar.instance;
                emcaVar3.g = i - 1;
                emcaVar3.b |= 16;
                return;
            case BACKUP_UPDATE:
            case BACKUP_UPDATE_FREQUENT:
            case BACKUP_UPDATE_RARE:
            case BACKUP_UPDATE_ADDITIONAL_FIELDS:
            case BACKUP_UPDATE_URI:
                emcdVar = bmraVar == bmra.MESSAGE_PART ? emcd.PARTS_UPDATE : emcd.UNSPECIFIED_BACKUP_TYPE;
                embzVar.copyOnWrite();
                emca emcaVar4 = (emca) embzVar.instance;
                emca emcaVar22 = emca.a;
                emcaVar4.c = emcdVar.w;
                int i2 = 1;
                emcaVar4.b |= 1;
                switch (bmqzVar) {
                }
                embzVar.copyOnWrite();
                emca emcaVar32 = (emca) embzVar.instance;
                emcaVar32.g = i2 - 1;
                emcaVar32.b |= 16;
                return;
            case BACKUP_UNKNOWN_OPERATION:
                break;
            default:
                throw new fctg();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzmx
    public final void b(emcw emcwVar) throws bzmw {
        emec emecVar;
        switch (this.a) {
            case INITIAL_RESTORE_NON_RETRIABLE:
            case INITIAL_RESTORE_MAX_RETRIED:
                switch (this.b) {
                    case BACKUP_KEY_OBJECT:
                        emecVar = emec.RESTORE_BACKUP_KEY;
                        break;
                    case ENCRYPTION_KEY_OBJECT:
                        emecVar = emec.RESTORE_ENCRYPTION_KEY;
                        break;
                    case PARTICIPANT:
                        emecVar = emec.RESTORE_PARTICIPANT;
                        break;
                    case CONVERSATION:
                        emecVar = emec.RESTORE_CONVERSATION;
                        break;
                    case MESSAGE_OBJECT:
                    case MESSAGE_PART:
                        emecVar = emec.RESTORE_MESSAGE;
                        break;
                    case UNKNOWN_CMS_DATA_TYPE:
                        emecVar = emec.RESTORE;
                        break;
                    default:
                        throw new fctg();
                }
            case BACKUP_CREATE:
            case BACKUP_UPDATE:
            case BACKUP_DELETE:
            case BACKUP_UPDATE_FREQUENT:
            case BACKUP_UPDATE_RARE:
            case BACKUP_UPDATE_ADDITIONAL_FIELDS:
            case BACKUP_UPDATE_URI:
            case BACKUP_UNKNOWN_OPERATION:
            case INCREMENTAL_BACKUP_CREATE:
                throw new bzmw();
            case INITIAL_BACKUP_CREATE:
                emecVar = emec.BACKUP;
                break;
            default:
                throw new fctg();
        }
        emcwVar.copyOnWrite();
        emcx emcxVar = (emcx) emcwVar.instance;
        emcx emcxVar2 = emcx.a;
        emcxVar.c = emecVar.s;
        emcxVar.b |= 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzmx
    public final void c(bmoy bmoyVar) {
        bmoyVar.c(this.a);
        bmoyVar.j(this.b);
        bmoyVar.h(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bzmu)) {
            return false;
        }
        bzmu bzmuVar = (bzmu) obj;
        return this.a == bzmuVar.a && this.b == bzmuVar.b && this.c == bzmuVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FailureContext(abandonedAction=" + this.a + ", cmsDataType=" + this.b + ", bugleTableType=" + this.c + ")";
    }
}
