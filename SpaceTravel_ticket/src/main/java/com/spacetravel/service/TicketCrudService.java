package com.spacetravel.service;

import com.spacetravel.dao.TicketDao;
import com.spacetravel.dao.ClientDao;
import com.spacetravel.dao.PlanetDao;
import com.spacetravel.entity.Ticket;
import com.spacetravel.entity.Client;
import com.spacetravel.entity.Planet;
import java.util.List;

public class TicketCrudService {
    private final TicketDao ticketDao;
    private final ClientDao clientDao;
    private final PlanetDao planetDao;

    public TicketCrudService(TicketDao ticketDao, ClientDao clientDao, PlanetDao planetDao) {
        this.ticketDao = ticketDao;
        this.clientDao = clientDao;
        this.planetDao = planetDao;
    }

    public Ticket create(Ticket ticket) {
        validateTicket(ticket);
        return ticketDao.save(ticket);
    }

    public Ticket getById(Long id) {
        return ticketDao.findById(id);
    }

    public List<Ticket> getAll() {
        return ticketDao.findAll();
    }

    public void delete(Ticket ticket) {
        ticketDao.delete(ticket);
    }

    private void validateTicket(Ticket ticket) {
        if (ticket.getClient() == null || clientDao.findById(ticket.getClient().getId()) == null) {
            throw new ValidationException("Ticket must have a valid client");
        }
        if (ticket.getFromPlanet() == null || planetDao.findById(ticket.getFromPlanet().getId()) == null) {
            throw new ValidationException("Ticket must have a valid fromPlanet");
        }
        if (ticket.getToPlanet() == null || planetDao.findById(ticket.getToPlanet().getId()) == null) {
            throw new ValidationException("Ticket must have a valid toPlanet");
        }
        if (ticket.getFromPlanet().equals(ticket.getToPlanet())) {
            throw new ValidationException("Ticket fromPlanet and toPlanet must be different");
        }
        if (ticket.getCreatedAt() == null) {
            throw new ValidationException("Ticket must have createdAt");
        }
    }
}
