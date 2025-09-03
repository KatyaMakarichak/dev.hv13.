package com.spacetravel.dao;

import com.spacetravel.entity.Ticket;

public class TicketDao extends BaseDao<Ticket, Long> {
    public TicketDao() {
        super(Ticket.class);
    }
}
