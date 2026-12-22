package org.apache.tvm;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes13.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes3.dex */
public class TVMType {
    public static final int FLOAT = 2;
    public static final int HANDLE = 4;
    public static final int INT = 0;
    public static final int UINT = 1;
    public final int bits;
    public final int lanes;
    public final int numOfBytes;
    public final int typeCode;

    public TVMType(String typeStr, int lanes) {
        int bitsTemp;
        this.lanes = lanes;
        if (typeStr.startsWith("int")) {
            this.typeCode = 0;
            bitsTemp = Integer.parseInt(typeStr.substring(3));
        } else if (typeStr.startsWith("uint")) {
            this.typeCode = 1;
            bitsTemp = Integer.parseInt(typeStr.substring(4));
        } else if (typeStr.startsWith("float")) {
            this.typeCode = 2;
            bitsTemp = Integer.parseInt(typeStr.substring(5));
        } else if (typeStr.startsWith("handle")) {
            this.typeCode = 4;
            bitsTemp = 64;
        } else {
            throw new IllegalArgumentException("Do not know how to handle type " + typeStr);
        }
        this.bits = bitsTemp == 0 ? 32 : bitsTemp;
        if ((this.bits & (this.bits - 1)) != 0 || this.bits < 8) {
            throw new IllegalArgumentException("Do not know how to handle type " + typeStr);
        }
        this.numOfBytes = this.bits / 8;
    }

    public TVMType(String typeStr) {
        this(typeStr, 1);
    }

    public int hashCode() {
        return (this.typeCode << 16) | (this.bits << 8) | this.lanes;
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof TVMType)) {
            return false;
        }
        TVMType otherInst = (TVMType) other;
        return this.bits == otherInst.bits && this.typeCode == otherInst.typeCode && this.lanes == otherInst.lanes;
    }

    public String toString() {
        String typeCodeStr;
        switch (this.typeCode) {
            case 0:
                typeCodeStr = "int";
                break;
            case 1:
                typeCodeStr = "uint";
                break;
            case 2:
                typeCodeStr = "float";
                break;
            case 3:
            default:
                typeCodeStr = "Unknown";
                break;
            case 4:
                typeCodeStr = "handle";
                break;
        }
        String str = typeCodeStr + this.bits;
        if (this.lanes != 1) {
            return str + "x" + this.lanes;
        }
        return str;
    }
}
