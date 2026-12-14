onEvent('player.spawn', () => {
  const player = Player.getPlayer()
  player.give('ftbquests:quest_book')
})