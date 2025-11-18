package com.jp.bloomfilter.service;

import redis.clients.jedis.commands.ProtocolCommand;
import redis.clients.jedis.util.SafeEncoder;

import redis.clients.jedis.commands.ProtocolCommand;
import redis.clients.jedis.util.SafeEncoder;

public enum BFCommand implements ProtocolCommand {

    RESERVE("BF.RESERVE"),
    ADD("BF.ADD"),
    EXISTS("BF.EXISTS");

    private final byte[] raw;

    BFCommand(String command) {
        this.raw = SafeEncoder.encode(command);
    }

    @Override
    public byte[] getRaw() {
        return raw;
    }
}
